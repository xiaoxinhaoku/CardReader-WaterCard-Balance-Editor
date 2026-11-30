# CardReader · 水卡余额修改器

> 原作者：**Shirky** · 应用包名 `com.skirky.cardreader` v1.0
> 安装包见 [Releases](../../releases)；本仓库收录该应用的核心源码、资源与实现说明。

一款基于 Android NFC 的 **MIFARE Classic 水卡 / 储值卡读写工具**：读余额、改余额、开卡（初始化业务扇区）、清除业务扇区。单 Activity 实现，只申请 NFC 权限，全程离线。

---

## 1. 功能详解

| 功能 | 界面入口 | 行为 |
| --- | --- | --- |
| 卡片识别 + 密钥校验 | 贴卡自动触发 | 读取卡片 UID；首次使用需输入该卡密钥（规则见 §3.2），校验通过后 UID 写入本地白名单，下次直接进入 |
| 读取余额 | 「读取测试」 | 读 Sector 10 的 Block 0，按 `(byte3<<8 \| byte2)/100` 解出余额并显示原始 16 字节十六进制 |
| 修改余额 | 「写入测试」 | 输入金额（两位小数，上限 50.00 元）→ 重算 Block 0 的 BCC 与校验位 → 同写 Block 0 与 Block 2 |
| 开卡（初始化） | 「开卡」 | 用出厂密钥 `FF FF FF FF FF FF` 写入 Block0=Init_Data、Block1=Init_Data_2、Block2=Init_Data，再把扇区尾块 Key A/B 改为派生密钥 |
| 清除业务扇区 | 「清除业务扇区」（二次确认「高危操作」） | 用派生密钥把 Block 0/1/2 全部写 0，密钥改回出厂默认，等于把卡恢复为未开卡状态 |

按钮是**三态自适应**的：贴卡后用「出厂 Key A 能否认证成功」判断卡片状态 —— 能 → 显示「开卡」；不能 → 显示「清除业务扇区」。所有写操作只使用 Key A。

异常处理：写卡过程中卡片离场会捕获 `SecurityException("Permission Denial")` 并提示「请勿移开卡片」；读块失败自动重试 3 次。

---

## 2. 能对什么卡生效

| 卡片 | 是否支持 | 原因 |
| --- | --- | --- |
| **MIFARE Classic 1K**（MF1S50，16 扇区 / 64 块） | ✅ | 有 Sector 10（Block 40–43），程序固定操作这里 |
| **MIFARE Classic 4K**（MF1S70，40 扇区 / 256 块） | ✅ | Sector 10 同样存在且块号一致 |
| MIFARE Classic Mini（5 扇区） | ❌ | 无 Sector 10，`sectorToBlock(10)` 越界 |
| MIFARE Ultralight / NTAG 系列 | ❌ | 非 Classic，无扇区/密钥体系 |
| CPU 卡、DESFire、Felica、ISO14443-4 卡 | ❌ | 不在 `MifareClassic` 范畴 |
| 手机侧限制 | — | 需 NFC 硬件**且支持 MIFARE Classic**（NXP 系 NCI 芯片）；部分机型只能读 UID，不能读写 Classic 扇区 |

技术过滤条件写在 `res/xml/nfc_tech.xml`：只声明 `android.nfc.tech.NfcA`，Activity 挂 `android.nfc.action.TECH_DISCOVERED`。

可改写的实际范围仅限 **Sector 10 的 Block 0/1/2 + 扇区尾块密钥**；卡内其它扇区（0 号厂商块、其它业务扇区）不触碰。

---

## 3. 工作原理

### 3.1 一次完整交互

```
贴卡 → NFC 前台调度(TECH_DISCOVERED/NfcA) → onNewIntent(Tag)
     → UID → hex
     → 查 SharedPreferences("NFC_UIDs"/"uids") 白名单
        ├─ 命中 → initCardData()
        └─ 未命中 → 弹「请输入此卡片的密钥」→ 比对 PwdGenerator(UID) → 通过则入库
     → initCardData(): 派生密钥认证 Sector 10 Key A（失败回落 FF..FF）
        → 读 Block 40/41/42/43 → 显示 UID / 密钥计算值 / 四块十六进制
        → 按 Key A 是否为出厂默认决定显示「开卡」或「清除业务扇区」
```

### 3.2 密钥算法

```java
PwdGenerator(uidHex) = "0A" + (~UID[0..2] 每字节取反) + "81"   // 6 字节 = Key A = Key B
```

| 卡 UID | 派生密钥 |
| --- | --- |
| `11 22 33 44` | `0A EE DD CC BB 81` |
| `DE AD BE EF` | `0A 21 52 41 10 81` |

密钥只由 UID 推导，无服务端参与 —— 拿到 UID 即可算出这张卡的密钥。

### 3.3 余额数据格式（Block 0，16 字节）

| 偏移 | 含义 | 规则 |
| --- | --- | --- |
| 0 | BCC | `XOR(byte1..byte15)` |
| 1 | 累加和 | `(byte2+byte3+byte4) & 0xFF` |
| 2 | 余额低字节 | `cents & 0xFF` |
| 3 | 余额高字节 | `(cents >> 8) & 0xFF` |
| 4 | 固定 | `0x00`（参与累加） |
| 5 | 累加和反码 | `~byte1 & 0xFF` |
| 6–14 | 保留 | 沿用卡上原值，不覆盖 |
| 15 | 尾部校验反码 | `~(byte1+…+byte14) & 0xFF` |

- 余额单位：**分**，小端，上限 50.00 元（代码中 `> 655.35` 的分支不可达）。
- 写入时 Block 0 与 Block 2 写**同一份数据**（镜像冗余），分两次写、无原子性。
- 参考实现：[`scripts/mifare_block0.py`](scripts/mifare_block0.py)（密钥推导 + 编解码 + 自校验）。

### 3.4 扇区布局（Sector 10）

| 块 | 内容 |
| --- | --- |
| Block 0 | 业务数据（余额，见 §3.3） |
| Block 1 | 预置业务头 `78 8D 04 01 88 72 AA 00 A0 01 01 00 00 01 01 25` |
| Block 2 | 余额镜像（与 Block 0 相同） |
| Block 3 | 扇区尾块：Key A(6) + 权限位(4) + Key B(6) |

`Init_Data`（开卡写入 Block 0/2 的模板）= `01 00 00 00 00 FF 00 00 00 00 01 00 00 01 00 FE`。

更完整的实现说明（含已知限制与调试断点）见 [docs/TECHNICAL.md](docs/TECHNICAL.md)。

---

## 4. 系统与安装要求

| 项 | 要求 |
| --- | --- |
| **最低系统版本** | **Android 10（API 29）** —— `minSdkVersion=29`，低于此版本无法安装 |
| 目标版本 | targetSdk / compileSdk 35（Android 15），Android 10–16 均可运行 |
| 硬件 | 必须带 NFC，且 NFC 控制器支持 MIFARE Classic 读写 |
| 权限 | 仅 `android.permission.NFC`（**无 INTERNET**，不存在联网校验或回传） |
| 安装方式 | 允许「安装未知来源应用」后安装 APK；包内为 v2/v3 签名 |
| 体积 | 15,223,861 字节（约 14.5 MB），含 arm64-v8a / armeabi-v7a / x86 / x86_64 四套原生库 |
| 元数据 | package `com.skirky.cardreader`，versionName 1.0 / versionCode 1，入口 `MainActivity` |

---

## 5. 仓库结构

```
.
├── AndroidManifest.xml                  # 应用清单
├── app/src/main/
│   ├── java/com/skirky/cardreader/      # MainActivity（全部业务逻辑，667 行）+ R
│   └── res/{layout,xml,values,mipmap-*} # 布局 / NFC 过滤 / 主题 / 图标
├── library/nfclib/                      # 依赖库 com.ppy.nfclib（18 个类）
├── prebuilt/                            # 预编译产物：classes.dex、lib/**/*.so、baseline profile
├── docs/TECHNICAL.md                    # 密钥、扇区、数据格式与已知限制
├── scripts/mifare_block0.py             # 密钥/Block0 参考实现（带 selftest）
└── NOTICE.md
```

> 本仓库收录核心源码、资源与说明文档，不含完整 Gradle 工程文件；`prebuilt/` 为可直接运行/对照的预编译产物。

## 6. 参考实现

```bash
python scripts/mifare_block0.py --selftest                      # 自校验
python scripts/mifare_block0.py --uid 11223344 --amount 12.34   # 由 UID 推密钥并生成目标块
python scripts/mifare_block0.py --block "01 D6 D2 04 00 29 00 00 00 00 01 00 00 01 00 28"
```

## 7. 合规提示

本仓库仅用于**自有卡片**的协议学习、数据备份与安全研究。改写储值卡金额可能违反发卡方条款或当地法律，后果由使用者自负。

## 8. 致谢

- 作者：**Shirky**（应用代码、UID 白名单机制、扇区与校验规则均出自其手）
- 安装包 SHA-256：`afa55df0a0254a61025f4e5ff0840d0a57ce33a571297ee7cdaadb378a76c940`
