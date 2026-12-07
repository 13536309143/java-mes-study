$ErrorActionPreference = 'Stop'
$repoRoot = Split-Path -Parent $PSScriptRoot
if ($env:JAVA_HOME) {
    $jdkBin = Join-Path $env:JAVA_HOME 'bin'
} else {
    $jdkBin = Split-Path -Parent (Get-Command javac -CommandType Application -ErrorAction Stop | Select-Object -First 1).Source
}
$compiler = Join-Path $jdkBin 'javac.exe'
$runtime = Join-Path $jdkBin 'java.exe'
if (!(Test-Path -LiteralPath $compiler) -or !(Test-Path -LiteralPath $runtime)) {
    throw 'A full JDK is required. Set JAVA_HOME to your JDK 21 directory.'
}
$compilerVersion = & $compiler -version 2>&1
if ($LASTEXITCODE -ne 0 -or "$compilerVersion" -notmatch '^javac 21(?:[.\s]|$)') {
    throw "JDK 21 is required. Found: $compilerVersion"
}
$destination = Join-Path $repoRoot 'build\week-01'
New-Item -ItemType Directory -Path $destination -Force | Out-Null
& $compiler --release 21 -encoding UTF-8 -d $destination (Join-Path $repoRoot 'exercises\week-01\src\HelloMes.java')
if ($LASTEXITCODE -ne 0) { throw 'Compilation failed.' }
& $runtime -cp $destination HelloMes
if ($LASTEXITCODE -ne 0) { throw 'Program failed.' }
