$ErrorActionPreference = "Stop"

$outputDir = Join-Path $PSScriptRoot "out"
$sourceFiles = Get-ChildItem -Path (Join-Path $PSScriptRoot "src") -Recurse -Filter *.java | ForEach-Object { $_.FullName }
$testFiles = Get-ChildItem -Path (Join-Path $PSScriptRoot "test") -Recurse -Filter *.java | ForEach-Object { $_.FullName }

New-Item -ItemType Directory -Force -Path $outputDir | Out-Null
javac -d $outputDir $sourceFiles $testFiles
java -cp $outputDir TestRunner
