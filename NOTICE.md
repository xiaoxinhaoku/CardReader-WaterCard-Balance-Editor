# NOTICE / 权利归属

本仓库是 `CardReader.apk`（`com.skirky.cardreader` v1.0）的反编译产物整理，仅用于互通性研究与协议分析。

- **原作者：@Skirky**。应用自有代码（`app/`、`AndroidManifest.xml`、`docs/`）版权归其所有；本仓库仅作学习与研究用途，不做商业分发。反编译作品的衍生使用请遵守所在司法辖区的法律与原始许可。
- **`library/nfclib/`**（`com.ppy.nfclib`）：随 APK 分发的第三方 NFC 库（Kotlin 编译产物），版权归其作者所有；上游未随包附带许可文本，此处按「随原制品一同分发」处理。
- **`binaries/`**（`classes*.dex`、`libdatastore_shared_counter.so`）：原始 APK 内的字节码与原生库，未作改动。
- **框架依赖**（AndroidX、Kotlin、KotlinX Coroutines、Material Components，均以 Apache License 2.0 发布）：源码未入仓，仅存在于 `binaries/classes*.dex` 中，可由 `scripts/decompile.ps1` 再生成。

若权利方认为本仓库内容不当，请提 issue，将立即移除相应部分。
