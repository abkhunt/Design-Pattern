

// ==================== ADAPTER PATTERN ====================
// Use Case: Multi-Format Media Player

interface MediaPlayer {
    void play(String filename);
}

class MP3Player {
    void playMP3(String filename) {
        System.out.println("🎵 Playing MP3: " + filename);
    }
}

class MP4Player {
    void playMP4(String filename) {
        System.out.println("🎬 Playing MP4: " + filename);
    }
}

class VLCPlayer {
    void playVLC(String filename) {
        System.out.println("📺 Playing VLC: " + filename);
    }
}

class MediaAdapter implements MediaPlayer {
    private MP3Player mp3;
    private MP4Player mp4;
    private VLCPlayer vlc;
    
    MediaAdapter() {
        mp3 = new MP3Player();
        mp4 = new MP4Player();
        vlc = new VLCPlayer();
    }
    
    public void play(String filename) {
        String ext = filename.substring(filename.lastIndexOf(".") + 1);
        
        switch (ext.toLowerCase()) {
            case "mp3":
                mp3.playMP3(filename);
                break;
            case "mp4":
                mp4.playMP4(filename);
                break;
            case "vlc":
            case "mkv":
                vlc.playVLC(filename);
                break;
            default:
                System.out.println("❌ Unsupported format: " + ext);
        }
    }
}

class UniversalPlayer implements MediaPlayer {
    private MediaAdapter adapter;
    
    UniversalPlayer() {
        adapter = new MediaAdapter();
    }
    
    public void play(String filename) {
        System.out.println("🎮 Universal Player loading: " + filename);
        adapter.play(filename);
    }
}

// ==================== DECORATOR PATTERN ====================
// Use Case: Coffee Shop Beverage Customization

interface Coffee {
    String getDescription();
    double cost();
}

class SimpleCoffee implements Coffee {
    public String getDescription() { return "Simple Coffee"; }
    public double cost() { return 2.00; }
}

abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;
    CoffeeDecorator(Coffee coffee) { this.coffee = coffee; }
}

class Milk extends CoffeeDecorator {
    Milk(Coffee coffee) { super(coffee); }
    public String getDescription() { return coffee.getDescription() + " + Milk"; }
    public double cost() { return coffee.cost() + 0.50; }
}

class Sugar extends CoffeeDecorator {
    Sugar(Coffee coffee) { super(coffee); }
    public String getDescription() { return coffee.getDescription() + " + Sugar"; }
    public double cost() { return coffee.cost() + 0.25; }
}

class Whip extends CoffeeDecorator {
    Whip(Coffee coffee) { super(coffee); }
    public String getDescription() { return coffee.getDescription() + " + Whipped Cream"; }
    public double cost() { return coffee.cost() + 0.75; }
}

class Caramel extends CoffeeDecorator {
    Caramel(Coffee coffee) { super(coffee); }
    public String getDescription() { return coffee.getDescription() + " + Caramel"; }
    public double cost() { return coffee.cost() + 1.00; }
}

// ==================== MAIN DEMO ====================
public class StructuralPatterns {
    public static void main(String[] args) {
        System.out.println("========== STRUCTURAL DESIGN PATTERNS ==========\n");
        
        // ADAPTER PATTERN DEMO
        System.out.println("--- 1. ADAPTER PATTERN: Media Player ---");
        UniversalPlayer player = new UniversalPlayer();
        
        System.out.println("\nPlaying different formats:");
        player.play("song.mp3");
        player.play("video.mp4");
        player.play("movie.mkv");
        player.play("document.pdf");
        
        // DECORATOR PATTERN DEMO
        System.out.println("\n\n--- 2. DECORATOR PATTERN: Coffee Shop ---");
        
        System.out.println("\nOrder 1:");
        Coffee coffee1 = new SimpleCoffee();
        System.out.println("☕ " + coffee1.getDescription());
        System.out.println("   Price: $" + coffee1.cost());
        
        System.out.println("\nOrder 2:");
        Coffee coffee2 = new Milk(new Sugar(new SimpleCoffee()));
        System.out.println("☕ " + coffee2.getDescription());
        System.out.println("   Price: $" + coffee2.cost());
        
        System.out.println("\nOrder 3:");
        Coffee coffee3 = new Caramel(new Whip(new Milk(new SimpleCoffee())));
        System.out.println("☕ " + coffee3.getDescription());
        System.out.println("   Price: $" + coffee3.cost());
        
        System.out.println("\nOrder 4:");
        Coffee coffee4 = new Whip(new Whip(new Sugar(new Milk(new SimpleCoffee()))));
        System.out.println("☕ " + coffee4.getDescription());
        System.out.println("   Price: $" + coffee4.cost());
    }
}