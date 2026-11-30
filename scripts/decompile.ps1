# 一键复现全量反编译
# 用法：pwsh -File scripts/decompile.ps1 -ApkPath "D:\path\to\CardReader.apk" [-Out "$PWD\full_dump"]
param(
    [Parameter(Mandatory = $true)][string]$ApkPath,
    [string]$Out = "",
    [string]$JadxJar = "",
    [switch]$NoSmali
)
$ErrorActionPreference = "Stop"
if (-not (Test-Path $ApkPath)) { throw "APK 不存在: $ApkPath" }
if (-not $Out) { $Out = Join-Path $PWD "full_dump" }

# 1) 定位 jadx（优先 CLI，其次 GUI 版 all.jar，最后 PATH）
$jadxExe = (Get-Command jadx -ErrorAction SilentlyContinue)
$jar = if ($JadxJar) { $JadxJar } elseif (Test-Path "D:\Apps\RE\jadx\lib") {
    Get-ChildItem "D:\Apps\RE\jadx\lib" -Filter "jadx-gui-*-all.jar" | Select-Object -First 1 -ExpandProperty FullName
} else { $null }

New-Item -ItemType Directory -Force -Path $Out | Out-Null
if ($jadxExe) {
    & jadx -d (Join-Path $Out "jadx_out") -j 8 $ApkPath
} elseif ($jar) {
    $java = "java"
    if (Test-Path "D:\Apps\RE\jdk") {
        $jdk = Get-ChildItem "D:\Apps\RE\jdk" -Directory | Select-Object -First 1
        if ($jdk) { $java = Join-Path $jdk.FullName "bin\java.exe" }
    }
    & $java -Xmx4g -cp $jar jadx.cli.JadxCLI -d (Join-Path $Out "jadx_out") -j 8 $ApkPath
} else {
    throw "未找到 jadx，请先安装：https://github.com/skylot/jadx/releases"
}

# 2) 可选 smali（apktool 在 PATH 时）
if (-not $NoSmali -and (Get-Command apktool -ErrorAction SilentlyContinue)) {
    & apktool d -f -o (Join-Path $Out "apktool_out") $ApkPath
} else {
    Write-Host "[skip] 未找到 apktool，跳过 smali（dex 已在 binaries/ 内，等价于全量字节码）"
}

# 3) 摘要
$src = Join-Path $Out "jadx_out\sources"
Write-Host ("java 文件数: " + (Get-ChildItem $src -Recurse -Filter *.java).Count)
Write-Host ("输出目录: " + (Resolve-Path $Out))
