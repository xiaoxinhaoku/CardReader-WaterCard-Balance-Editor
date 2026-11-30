# CardReader APK 逆向工程

`CardReader`（`com.skirky.cardreader` v1.0）是一个基于 Android NFC 的 **MIFARE Classic 卡片读写工具**：读余额、改余额、开卡（格式化业务扇区）、清除业务扇区，并对卡片 UID 做密钥白名单校验。

本仓库是该 APK 的完整反编译产物整理，用于协议/算法分析与二次开发参考。

## 基本信息

| 项 | 值 |
| --- | --- |
| 包名 | `com.skirky.cardreader` |
| 版本 | 1.0（versionCode 1） |
| minSdk / targetSdk / compileSdk | 29 / 35 / 35 |
| 入口 | `com.skirky.cardreader.MainActivity`（唯一 Activity） |
| 权限 | `android.permission.NFC`（无网络权限，纯离线） |
| 技术卡类型 | `NfcA` + `android.nfc.tech.MifareClassic` |
| 原生库 | 仅 `libdatastore_shared_counter.so`（androidx.datastore 自带，与业务无关） |
| 签名 | 仅 v2/v3（APK 内无 v1 签名文件） |
| APK SHA-256 | `afa55df0a0254a61025f4e5ff0840d0a57ce33a571297ee7cdaadb378a76c940` |
| APK 大小 | 15,223,861 字节 |

## 目录结构

```
.
├── AndroidManifest.xml                 # 反编译后的清单（含 NFC intent-filter / meta-data）
├── app/src/main/java/...               # 应用自有代码（2 个类）
│   └── com/skirky/cardreader/
│       ├── MainActivity.java           # 全部业务逻辑（667 行）
│       └── R.java
├── app/src/main/res/                   # 应用自有资源（3 个布局 + values + 图标）
│   ├── layout/{activity_main,dialog_input,dialog_enter_pwd}.xml
│   ├── xml/{nfc_tech,backup_rules,data_extraction_rules}.xml
│   └── values/{strings,themes}.xml
├── library/nfclib/                     # 随包引入的第三方 NFC 库 com.ppy.nfclib（Kotlin 编译产物）
├── binaries/                           # 原始字节码与原生库（100% 保真，未改动）
│   ├── classes.dex / classes2.dex
│   ├── lib/{arm64-v8a,armeabi-v7a,x86,x86_64}/libdatastore_shared_counter.so
│   └── assets/dexopt/{baseline.prof,baseline.profm}
├── docs/ANALYSIS.md                    # 逆向分析：密钥算法、扇区布局、数据格式、缺陷
├── scripts/decompile.ps1               # 一键复现全量反编译
└── NOTICE.md
```

## 核心结论（详见 [docs/ANALYSIS.md](docs/ANALYSIS.md)）

- **密钥由卡 UID 直接推导，无服务端参与**：`key = 0A | ~UID[0..2] | 81`，即 `PwdGenerator(uid)` 生成 6 字节 MIFARE Key A/B。
- **业务扇区固定为 Sector 10**（`mifareClassic.sectorToBlock(10)`），Block 0/1/2 承载数据，Block 3 为扇区尾块（存放 Key A / 权限 / Key B）。
- **余额位于 Block 0（与 Block 2 同步写）**，小端 16 位，单位分：`balance = (byte[3] << 8 | byte[2]) / 100`，上限硬编码 50.00 元。
- **数据无签名**，校验只有 BCC（byte0 = XOR(byte1..15)）、累加和（byte1）、反码（byte5/byte15），可任意构造。
- **UID 白名单明文存于 SharedPreferences**（`NFC_UIDs` / `uids`，JSON 数组），输入 `PwdGenerator(uid)` 即通过校验并落盘。
- 无网络、无埋点、无远控：整个应用只有 1 个 Activity + 1 个第三方 NFC 库。

## 复现

```powershell
pwsh -File scripts/decompile.ps1 -ApkPath "D:\path\to\CardReader.apk"
```

或手工：

```bash
jadx -d out CardReader.apk          # Java 源码 + 资源
apktool d CardReader.apk -o smali   # smali（本仓库未收录，体积大且与 dex 等价）
```

## 说明

- `app/` 与 `AndroidManifest.xml`、`binaries/` 来自 jadx 直接输出 / 原始 APK 抽取，未改动任何字节。
- androidx / Kotlin / Material 等框架依赖的源码体积约 40 MB（4998 个 .java），未入仓；其完整字节码在 `binaries/classes*.dex` 中，用一条 `jadx` 命令即可再生成。
- jadx 1.5.6 对框架内部方法有 101 处 `RegionMakerVisitor` 反编译失败（集中在 `androidx.recyclerview`、`kotlinx.coroutines`），**应用自有代码零失败**。
- 反编译产物版权归原作者及各库权利方，许可见 [NOTICE.md](NOTICE.md)。
