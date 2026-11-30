# 技术说明：密钥、扇区与数据格式

目标应用：`com.skirky.cardreader` v1.0（`CardReader.apk`，SHA-256 `afa55df0…76c940`）
全部业务逻辑集中在 `MainActivity`（667 行）；`com.ppy.nfclib` 为随应用附带的 NFC 库，业务侧未实际使用。

---

## 1. 应用结构与调用链

```
MainActivity (唯一 Activity, LAUNCHER + TECH_DISCOVERED)
├─ onCreate()      初始化 Material3 / edge-to-edge / 4 个按钮 / NFC 可用性检查
├─ onResume()      enableForegroundDispatch(PendingIntent, tech-list = {{NfcA}})
├─ onPause()       disableForegroundDispatch
├─ onNewIntent()   收到 Tag → 读 UID → 查白名单 → 未命中则弹密钥框 → initCardData()
├─ initCardData()  存 mTag；用派生密钥读 Sector10 的 Block0..3 并显示；按 Key A 是否为出厂默认决定显示「开卡」或「清除业务扇区」
├─ WriteCardButton  → 弹输入框 → modifyCardBalance()
├─ ReadCardButton   → 读 Block0 → 解码余额
├─ FormatCardButton → 写 Init_Data / Init_Data_2 → 改密钥为派生密钥
└─ EraseCardButton  → 写全 0 → 密钥改回出厂默认
```

NFC 技术过滤：`res/xml/nfc_tech.xml` 只声明 `android.nfc.tech.NfcA`；清单中该 Activity 挂 `android.nfc.action.TECH_DISCOVERED`。

声明的 `private NfcManagerCompat mReaderManager;` **从未赋值**，属未使用的依赖。

---

## 2. 密钥算法（核心）

```java
public static String PwdGenerator(String uidHex) {
    return "0A" + invertHexString(uidHex) + "81";
}
public static String invertHexString(String s) {   // 逐字节按位取反，%02X
    ... (~Integer.parseInt(s.substring(i, i+2), 16)) & 0xFF ...
}
private byte[] parseKey(String s) {                // 取前 12 个 hex 字符 = 6 字节
    // b[i] = (byte) Integer.parseInt(s.substring(i*2, i*2+2), 16)
}
```

即 **6 字节 MIFARE Key A / Key B = `0A` ‖ `~UID[0..2]` ‖ `81`**。

| 卡 UID | 派生密钥（Key A = Key B） |
| --- | --- |
| `11 22 33 44` | `0A EE DD CC BB 81` |
| `DE AD BE EF` | `0A 21 52 41 10 81` |
| `04 A2 1B 5C 66 80 00`（7 字节 UID） | `0A FB 5D E4 A3 81`（只取前 3 字节取反） |

要点：
- 密钥完全由 UID 推导，无服务端、无随机盐、无版本号。
- `parseKey` 固定只吃 6 字节，7/10 字节 UID 卡会被截断。
- 开卡时 Key A 与 Key B 设为相同值。

---

## 3. 扇区与数据块布局

固定操作 **Sector 10**（`sectorToBlock(10)`；1K 卡为 Block 40–43，4K 卡同样为 40–43）。

| 块 | 用途 | 内容 |
| --- | --- | --- |
| Block 0 | 业务数据（余额） | 16 字节自定义结构，见 §4；写入时与 Block 2 同步写同一份数据 |
| Block 1 | 业务数据 2 | `Init_Data_2` = `78 8D 04 01 88 72 AA 00 A0 01 01 00 00 01 01 25`（疑为卡类型/商户/有效期等预置头） |
| Block 2 | 业务数据（余额，镜像） | 与 Block 0 相同 |
| Block 3 | 扇区尾块 | Key A(6) + AccessBits(4) + Key B(6)；开卡后 = 派生密钥，清除后 = `FF FF FF FF FF FF` |

出厂默认密钥 `MifareClassic.KEY_DEFAULT` = `FF FF FF FF FF FF`，作为认证兜底：

```java
boolean ok = mifareClassic.authenticateSectorWithKeyA(sector, derivedKey);
if (!ok) ok = mifareClassic.authenticateSectorWithKeyA(sector, MifareClassic.KEY_DEFAULT);
```

`initCardData()` 用「Key A 出厂默认能否认证成功」区分卡片状态：成功 → 显示「开卡」，失败 → 显示「清除业务扇区」。写操作只用 **Key A**。

---

## 4. Block 0 数据编码

16 字节结构（`modifyCardBalance` / `getDataWithBlockHexStr`）：

| 偏移 | 含义 | 生成规则 |
| --- | --- | --- |
| 0 | BCC | `byte0 = XOR(byte1..byte15)` |
| 1 | 累加和 | `(byte2 + byte3 + byte4) & 0xFF` |
| 2 | 余额低字节 | `cents & 0xFF` |
| 3 | 余额高字节 | `(cents >> 8) & 0xFF` |
| 4 | 固定 | `0x00`（参与累加和） |
| 5 | 累加和反码 | `~byte1 & 0xFF` |
| 6–14 | 保留 | 沿用卡上原有字节（不覆盖） |
| 15 | 校验反码 | `~(byte1 + … + byte14) & 0xFF` |

- 余额单位：**分**，小端（`balance = ((byte3 << 8) | byte2) / 100.0`）。
- 写入顺序：先读 Block 0 → 用上表重算 → 写 Block 0 与 Block 2（两次写同一份数据）。
- 输入限制：`new BigDecimal(input).setScale(2, HALF_UP)`；`if (v > 50.0 || v > 655.35) 超出限制` —— 第二个条件不可达，实际上限 50.00 元。

`Init_Data`（开卡时写入 Block 0 与 Block 2 的模板）：
`01 00 00 00 00 FF 00 00 00 00 01 00 00 01 00 FE`
`Void_Data`（清除用）：16 × `00`。

---

## 5. 四个功能的行为

| 按钮（文案） | 触发链 | 实际动作 |
| --- | --- | --- |
| 读取测试 | `ReadCardButton` → `readCardData(10,0,derivedKey)` | 读 Block 0，弹窗显示 `余额:x.xx` + 原始十六进制（最多重试 3 次，失败回落出厂 Key A）。`Long.parseLong(hex.substring(6,10))` 的结果未使用 |
| 写入测试 | 弹 `dialog_input`（数字键盘）→ `modifyCardBalance` | 按 §4 重算 Block 0 并写 Block 0 + Block 2；随后刷新界面十六进制 |
| 开卡 | `FormatCardButton` | Block0=Init_Data、Block1=Init_Data_2、Block2=Init_Data（均用出厂 Key A 写），再把 Sector 10 的 Key A/B 改为派生密钥；成功后按钮隐藏 |
| 清除业务扇区 | `EraseCardButton`（二次确认「高危操作」） | Block0/1/2 全写 0（用派生密钥），Key A/B 改回 `FF…FF`；成功后按钮隐藏 |

异常分支：捕获 `SecurityException` 且信息含 `Permission Denial` → Toast「请勿移开卡片」（对应卡片中途离场）。

---

## 6. UID 白名单

```java
SharedPreferences sp = getSharedPreferences("NFC_UIDs", MODE_PRIVATE);
JSONArray uids = new JSONArray(sp.getString("uids", "[]"));
// 命中 → initCardData(tag)
// 未命中 → 弹「请输入此卡片的密钥」，比对 editText.trim().equalsIgnoreCase(PwdGenerator(uid))
```

- 明文 JSON 数组存 UID 十六进制串，`allowBackup=true` → 备份/root 可直接读取。
- 密钥校验是本地字符串比对，会算 `0A+~UID+81` 即通过。

---

## 7. 已知限制与风险点

1. **密钥可预测**：Key = f(UID)，无设备侧/服务端因子；NFC 一刷即得 UID。
2. **无完整性保护**：Block 0 只有 BCC + 累加和，可任意构造金额；Block 1 的业务头无校验。
3. **余额上限是前端约束**：`>50.00` 拦截只发生在输入框回调里，直接写卡不受限，`655.35` 分支不可达。
4. **双写无原子性**：Block 0 与 Block 2 分两次写，中途离场会出现两块不一致（读侧只读 Block 0，不会立即暴露）。
5. **白名单可被清空**：SharedPreferences 明文，`adb backup` / root 可改；校验失败不锁定。
6. **无网络权限**：不存在云端校验或回传，安全性完全依赖「密钥不可猜」。
7. 代码层遗留：`String.format(Locale.CHINA, "%02X", Integer.parseInt("10") * 4)`、`Long.parseLong(...)` 结果未使用；`mReaderManager` 未初始化。

---

## 8. 调试要点

- 复刻范围：只需 `NfcA` + `MifareClassic`，`sectorToBlock(10)`、`authenticateSectorWithKeyA/B`、`readBlock`、`writeBlock` 四个 API。
- 建议断点：
  - `MainActivity.PwdGenerator(String)` → 查看派生密钥
  - `MainActivity.modifyCardBalance(Tag,byte[],int,byte[])` → 查看 cents 与最终 16 字节
  - `MainActivity.getDataWithBlockHexStr(byte[],String[])` → 查看校验位重算过程
- 参考实现：`scripts/mifare_block0.py`（密钥推导 / Block0 编解码 / 自校验），可直接校验真实卡 dump。

---

## 9. 依赖清单（版本）

`androidx.activity 1.10.0`、`appcompat 1.7.0`、`constraintlayout 2.2.0`、`core 1.13.0`、`core-ktx 1.13.0`、`datastore 1.1.2`、`fragment 1.5.4`、`lifecycle-*`、`recyclerview 1.1.0`、`viewpager2 1.0.0`、`profileinstaller 1.4.0`、`com.google.android.material 1.12.0`、`kotlinx-coroutines 1.7.3`；自有库 `com.ppy.nfclib`（含 `NfcCardReader` / `JellyBeanCardReader` / `KikKatCardReader` 三层适配）。
