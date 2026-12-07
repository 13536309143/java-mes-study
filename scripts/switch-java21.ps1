param()
$ErrorActionPreference = 'Stop'
$jdkHome = 'C:\Program Files\Java\jdk-21'
$repoRoot = Split-Path -Parent $PSScriptRoot
$localDirectory = Join-Path $repoRoot '.local'
New-Item -ItemType Directory -Path $localDirectory -Force | Out-Null
$resultPath = Join-Path $localDirectory 'java21-switch-result.json'
$identity = [Security.Principal.WindowsIdentity]::GetCurrent()
$principal = [Security.Principal.WindowsPrincipal]::new($identity)
if (!$principal.IsInRole([Security.Principal.WindowsBuiltInRole]::Administrator)) {
    throw 'Administrator rights are required to update the system PATH. Run this script in an elevated PowerShell.'
}
$backupPath = Join-Path $localDirectory ('java-environment-before-' + (Get-Date -Format 'yyyyMMdd-HHmmss-fff') + '.json')
$backup = [ordered]@{
    CapturedAt = (Get-Date).ToString('o')
    UserName = $identity.Name
    MachinePath = [Environment]::GetEnvironmentVariable('Path', 'Machine')
    MachineJavaHome = [Environment]::GetEnvironmentVariable('JAVA_HOME', 'Machine')
    UserPath = [Environment]::GetEnvironmentVariable('Path', 'User')
    UserJavaHome = [Environment]::GetEnvironmentVariable('JAVA_HOME', 'User')
}
$backup | ConvertTo-Json -Depth 3 | Set-Content -LiteralPath $backupPath -Encoding UTF8
$changed = $false
try {
    $jdkBin = Join-Path $jdkHome 'bin'
    if (!(Test-Path -LiteralPath (Join-Path $jdkBin 'java.exe')) -or !(Test-Path -LiteralPath (Join-Path $jdkBin 'javac.exe'))) {
        throw 'JDK 21 is missing.'
    }
    $entries = @($backup.MachinePath -split ';' | Where-Object {
        $entry = $_.Trim().TrimEnd('\')
        $entry -and
        $entry -ine $jdkBin -and
        $entry -ine (Join-Path $jdkHome 'jre\bin') -and
        $entry -notmatch '(?i)^C:\\Program Files(?: \(x86\))?\\Common Files\\Oracle\\Java\\(?:java8path|javapath)$'
    })
    $newPath = (@($jdkBin) + $entries) -join ';'
    $changed = $true
    [Environment]::SetEnvironmentVariable('Path', $newPath, 'Machine')
    [Environment]::SetEnvironmentVariable('JAVA_HOME', $jdkHome, 'Machine')
    [Environment]::SetEnvironmentVariable('JAVA_HOME', $jdkHome, 'User')
    $env:JAVA_HOME = $jdkHome
    $env:Path = $newPath + ';' + [Environment]::GetEnvironmentVariable('Path', 'User')
    $javaCommand = (Get-Command java -CommandType Application | Select-Object -First 1).Source
    $javacCommand = (Get-Command javac -CommandType Application | Select-Object -First 1).Source
    if ($javaCommand -ine (Join-Path $jdkBin 'java.exe') -or $javacCommand -ine (Join-Path $jdkBin 'javac.exe')) {
        throw 'Default Java commands did not resolve to JDK 21.'
    }
    # cmd captures native stderr without Windows PowerShell treating it as an error.
    $runtimeVersion = (& $env:ComSpec /d /c 'java -version 2>&1' | Out-String).Trim()
    if ($LASTEXITCODE -ne 0 -or $runtimeVersion -notmatch 'version "21(?:[.\"]|$)') { throw 'Java runtime validation failed.' }
    $compilerVersion = (& $env:ComSpec /d /c 'javac -version 2>&1' | Out-String).Trim()
    if ($LASTEXITCODE -ne 0 -or $compilerVersion -notmatch '^javac 21(?:[.\s]|$)') { throw 'Java compiler validation failed.' }
    Add-Type -TypeDefinition @'
using System;
using System.Runtime.InteropServices;
public class JavaEnvironmentNotification {
    [DllImport("user32.dll", CharSet = CharSet.Unicode, SetLastError = true)]
    public static extern IntPtr SendMessageTimeout(IntPtr hwnd, uint msg, UIntPtr wparam, string lparam, uint flags, uint timeout, out UIntPtr result);
}
'@
    $notificationResult = [UIntPtr]::Zero
    [void][JavaEnvironmentNotification]::SendMessageTimeout([IntPtr]0xffff, 0x001A, [UIntPtr]::Zero, 'Environment', 2, 5000, [ref]$notificationResult)
    [ordered]@{
        Status = 'success'
        CompletedAt = (Get-Date).ToString('o')
        BackupPath = $backupPath
        JavaHome = $env:JAVA_HOME
        JavaCommand = $javaCommand
        JavacCommand = $javacCommand
        RuntimeVersion = $runtimeVersion
        CompilerVersion = $compilerVersion
    } | ConvertTo-Json | Set-Content -LiteralPath $resultPath -Encoding UTF8
} catch {
    $failure = $_.Exception.Message
    $rollbackStatus = 'not needed'
    if ($changed) {
        try {
            [Environment]::SetEnvironmentVariable('Path', $backup.MachinePath, 'Machine')
            [Environment]::SetEnvironmentVariable('JAVA_HOME', $backup.MachineJavaHome, 'Machine')
            [Environment]::SetEnvironmentVariable('JAVA_HOME', $backup.UserJavaHome, 'User')
            $rollbackStatus = 'success'
        } catch { $rollbackStatus = $_.Exception.Message }
    }
    @{ Status = 'failed'; Error = $failure; Rollback = $rollbackStatus; BackupPath = $backupPath } |
        ConvertTo-Json | Set-Content -LiteralPath $resultPath -Encoding UTF8
    exit 1
}
