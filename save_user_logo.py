from PIL import Image
import os

def create_launcher_icons():
    """
    Reads user_logo.png and generates all Android launcher icon sizes.
    Place your logo as 'user_logo.png' in the project root before running.
    """
    
    # Check if user logo exists
    if not os.path.exists('user_logo.png'):
        print("❌ ERROR: user_logo.png not found!")
        print("\nPlease save your logo image as 'user_logo.png' in the project root directory.")
        print("Then run this script again.")
        return
    
    print("📱 Processing your custom logo...")
    
    try:
        # Load the user's logo
        logo = Image.open('user_logo.png')
        
        # Convert to RGBA if needed
        if logo.mode != 'RGBA':
            logo = logo.convert('RGBA')
        
        print(f"   Original size: {logo.size[0]}x{logo.size[1]}")
        
        # Define Android launcher icon sizes
        sizes = [
            ("mdpi", 48),
            ("hdpi", 72),
            ("xhdpi", 96),
            ("xxhdpi", 144),
            ("xxxhdpi", 192),
        ]
        
        # Create directories if they don't exist
        for density, _ in sizes:
            os.makedirs(f"app/src/main/res/mipmap-{density}", exist_ok=True)
        
        # Generate all sizes
        for density, size in sizes:
            # Resize with high-quality resampling
            resized = logo.resize((size, size), Image.Resampling.LANCZOS)
            
            # Save both normal and round variants
            normal_path = f"app/src/main/res/mipmap-{density}/ic_launcher.png"
            round_path = f"app/src/main/res/mipmap-{density}/ic_launcher_round.png"
            
            resized.save(normal_path, 'PNG')
            resized.save(round_path, 'PNG')
            
            print(f"   ✓ Created {density} ({size}x{size})")
        
        # Delete old .webp files if they exist
        print("\n🗑️  Cleaning up old .webp files...")
        for density, _ in sizes:
            webp_files = [
                f"app/src/main/res/mipmap-{density}/ic_launcher.webp",
                f"app/src/main/res/mipmap-{density}/ic_launcher_round.webp"
            ]
            for webp_file in webp_files:
                if os.path.exists(webp_file):
                    os.remove(webp_file)
                    print(f"   ✓ Deleted {webp_file}")
        
        print("\n✅ Logo integration complete!")
        print("\nNext steps:")
        print("1. Run: .\\gradlew.bat clean")
        print("2. Run: .\\gradlew.bat installDebug")
        print("3. Check your app icon on the device!")
        
    except Exception as e:
        print(f"\n❌ Error processing logo: {e}")
        print("\nMake sure:")
        print("1. user_logo.png exists in the project root")
        print("2. Pillow is installed: pip install Pillow")
        print("3. The image file is not corrupted")

if __name__ == "__main__":
    print("=" * 60)
    print("  MindMateAI - Custom Logo Integration")
    print("=" * 60)
    print()
    create_launcher_icons()
