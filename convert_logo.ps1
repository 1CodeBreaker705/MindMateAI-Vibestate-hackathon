# PowerShell script to resize logo for Android
# This uses .NET System.Drawing (built into Windows)

Write-Host "============================================================" -ForegroundColor Cyan
Write-Host "  MindMateAI - Logo Conversion Script" -ForegroundColor Cyan
Write-Host "============================================================" -ForegroundColor Cyan
Write-Host ""

# Check if user_logo.png exists
if (-not (Test-Path "user_logo.png")) {
    Write-Host "ERROR: user_logo.png not found!" -ForegroundColor Red
    Write-Host "Please save your brain logo as 'user_logo.png' in this folder." -ForegroundColor Yellow
    exit
}

Write-Host "Found user_logo.png - Processing..." -ForegroundColor Green
Write-Host ""

# Load System.Drawing assembly
Add-Type -AssemblyName System.Drawing

# Load the source image
$sourceImage = [System.Drawing.Image]::FromFile((Resolve-Path "user_logo.png").Path)
Write-Host "Original size: $($sourceImage.Width)x$($sourceImage.Height)" -ForegroundColor Cyan

# Define Android launcher icon sizes
$sizes = @{
    "mdpi" = 48
    "hdpi" = 72
    "xhdpi" = 96
    "xxhdpi" = 144
    "xxxhdpi" = 192
}

# Function to resize image with high quality
function Resize-Image {
    param (
        [System.Drawing.Image]$Image,
        [int]$Width,
        [int]$Height
    )
    
    $resizedImage = New-Object System.Drawing.Bitmap($Width, $Height)
    $graphics = [System.Drawing.Graphics]::FromImage($resizedImage)
    
    # High quality settings
    $graphics.InterpolationMode = [System.Drawing.Drawing2D.InterpolationMode]::HighQualityBicubic
    $graphics.SmoothingMode = [System.Drawing.Drawing2D.SmoothingMode]::HighQuality
    $graphics.PixelOffsetMode = [System.Drawing.Drawing2D.PixelOffsetMode]::HighQuality
    $graphics.CompositingQuality = [System.Drawing.Drawing2D.CompositingQuality]::HighQuality
    
    $graphics.DrawImage($Image, 0, 0, $Width, $Height)
    $graphics.Dispose()
    
    return $resizedImage
}

# Process each size
foreach ($density in $sizes.Keys | Sort-Object) {
    $size = $sizes[$density]
    $folder = "app\src\main\res\mipmap-$density"
    
    # Create folder if it doesn't exist
    if (-not (Test-Path $folder)) {
        New-Item -ItemType Directory -Path $folder -Force | Out-Null
    }
    
    # Resize image
    $resized = Resize-Image -Image $sourceImage -Width $size -Height $size
    
    # Save as ic_launcher.png
    $outputPath = Join-Path $folder "ic_launcher.png"
    $resized.Save($outputPath, [System.Drawing.Imaging.ImageFormat]::Png)
    
    # Also save as ic_launcher_round.png
    $outputPathRound = Join-Path $folder "ic_launcher_round.png"
    $resized.Save($outputPathRound, [System.Drawing.Imaging.ImageFormat]::Png)
    
    $resized.Dispose()
    
    Write-Host "  [OK] Created $density (${size}x${size})" -ForegroundColor Green
}

# Save a 96x96 version for drawable folder
$drawableFolder = "app\src\main\res\drawable"
if (-not (Test-Path $drawableFolder)) {
    New-Item -ItemType Directory -Path $drawableFolder -Force | Out-Null
}
$drawable96 = Resize-Image -Image $sourceImage -Width 96 -Height 96
$drawablePath = Join-Path $drawableFolder "logo_mindmateai.png"
$drawable96.Save($drawablePath, [System.Drawing.Imaging.ImageFormat]::Png)
$drawable96.Dispose()
Write-Host "  [OK] Created drawable logo (96x96)" -ForegroundColor Green

# Clean up
$sourceImage.Dispose()

Write-Host ""
Write-Host "Cleaning up old files..." -ForegroundColor Yellow

# Delete old .webp and .xml files
foreach ($density in $sizes.Keys) {
    $folder = "app\src\main\res\mipmap-$density"
    
    # Delete .webp files
    Get-ChildItem -Path $folder -Filter "*.webp" -ErrorAction SilentlyContinue | Remove-Item -Force
}

# Delete old XML logos
$xmlFiles = @(
    "app\src\main\res\drawable\logo_mindmateai.xml",
    "app\src\main\res\drawable\ic_launcher_foreground.xml"
)

foreach ($xmlFile in $xmlFiles) {
    if (Test-Path $xmlFile) {
        Remove-Item $xmlFile -Force
        Write-Host "  [OK] Deleted $xmlFile" -ForegroundColor Green
    }
}

Write-Host ""
Write-Host "============================================================" -ForegroundColor Green
Write-Host "  Logo conversion complete!" -ForegroundColor Green
Write-Host "============================================================" -ForegroundColor Green
Write-Host ""
Write-Host "Next steps:" -ForegroundColor Cyan
Write-Host "1. Run: .\gradlew.bat clean" -ForegroundColor White
Write-Host "2. Run: .\gradlew.bat installDebug" -ForegroundColor White
Write-Host "3. Check your app - the brain logo should now appear!" -ForegroundColor White
Write-Host ""
Write-Host "Your beautiful brain logo is now integrated! " -NoNewline -ForegroundColor Yellow
Write-Host "🧠✨" -ForegroundColor Magenta
