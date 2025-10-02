

abstract class Vehicle {
    protected String type;
    protected int wheels;
    
    abstract void manufacture();
    void display() {
        System.out.println("   Type: " + type + ", Wheels: " + wheels);
    }
}

class Car extends Vehicle {
    Car() { type = "Car"; wheels = 4; }
    void manufacture() {
        System.out.println("🚗 Manufacturing Car...");
        display();
        System.out.println("   ✓ Installing engine, doors, airbags");
    }
}

class Bike extends Vehicle {
    Bike() { type = "Bike"; wheels = 2; }
    void manufacture() {
        System.out.println("🏍️ Manufacturing Bike...");
        display();
        System.out.println("   ✓ Installing engine, handlebars, exhaust");
    }
}

class Truck extends Vehicle {
    Truck() { type = "Truck"; wheels = 6; }
    void manufacture() {
        System.out.println("🚚 Manufacturing Truck...");
        display();
        System.out.println("   ✓ Installing heavy engine, cargo bed, hydraulics");
    }
}

class VehicleFactory {
    static Vehicle createVehicle(String type) {
        switch (type.toLowerCase()) {
            case "car": return new Car();
            case "bike": return new Bike();
            case "truck": return new Truck();
            default: throw new IllegalArgumentException("Unknown type: " + type);
        }
    }
}

// ==================== BUILDER PATTERN ====================
// Use Case: Custom Pizza Ordering System

class Pizza {
    private String size;
    private String crust;
    private boolean cheese, pepperoni, mushrooms, olives;
    
    private Pizza(Builder builder) {
        this.size = builder.size;
        this.crust = builder.crust;
        this.cheese = builder.cheese;
        this.pepperoni = builder.pepperoni;
        this.mushrooms = builder.mushrooms;
        this.olives = builder.olives;
    }
    
    void display() {
        System.out.println("🍕 Pizza: " + size + ", " + crust + " crust");
        System.out.print("   Toppings: ");
        String toppings = "";
        if (cheese) toppings += "Cheese, ";
        if (pepperoni) toppings += "Pepperoni, ";
        if (mushrooms) toppings += "Mushrooms, ";
        if (olives) toppings += "Olives, ";
        System.out.println(toppings.isEmpty() ? "None" : toppings.substring(0, toppings.length()-2));
    }
    
    double price() {
        double base = size.equals("Large") ? 12.99 : size.equals("Medium") ? 9.99 : 7.99;
        double toppingCost = 0;
        if (cheese) toppingCost += 1.5;
        if (pepperoni) toppingCost += 2.0;
        if (mushrooms) toppingCost += 1.5;
        if (olives) toppingCost += 1.0;
        return base + toppingCost;
    }
    
    static class Builder {
        private String size, crust;
        private boolean cheese, pepperoni, mushrooms, olives;
        
        Builder(String size, String crust) {
            this.size = size;
            this.crust = crust;
        }
        
        Builder addCheese() { cheese = true; return this; }
        Builder addPepperoni() { pepperoni = true; return this; }
        Builder addMushrooms() { mushrooms = true; return this; }
        Builder addOlives() { olives = true; return this; }
        
        Pizza build() { return new Pizza(this); }
    }
}

// ==================== MAIN DEMO ====================
public class CreationalPatterns {
    public static void main(String[] args) {
        System.out.println("========== CREATIONAL DESIGN PATTERNS ==========\n");
        
        // FACTORY PATTERN DEMO
        System.out.println("--- 1. FACTORY PATTERN: Vehicle Manufacturing ---");
        
        System.out.println("\nOrder 1:");
        Vehicle car = VehicleFactory.createVehicle("car");
        car.manufacture();
        
        System.out.println("\nOrder 2:");
        Vehicle bike = VehicleFactory.createVehicle("bike");
        bike.manufacture();
        
        System.out.println("\nOrder 3:");
        Vehicle truck = VehicleFactory.createVehicle("truck");
        truck.manufacture();
        
        // BUILDER PATTERN DEMO
        System.out.println("\n\n--- 2. BUILDER PATTERN: Pizza Builder ---");
        
        System.out.println("\nPizza 1:");
        Pizza margherita = new Pizza.Builder("Medium", "Thin")
                .addCheese()
                .build();
        margherita.display();
        System.out.println("   Price: $" + margherita.price());
        
        System.out.println("\nPizza 2:");
        Pizza deluxe = new Pizza.Builder("Large", "Thick")
                .addCheese()
                .addPepperoni()
                .addMushrooms()
                .addOlives()
                .build();
        deluxe.display();
        System.out.println("   Price: $" + deluxe.price());
        
        System.out.println("\nPizza 3:");
        Pizza simple = new Pizza.Builder("Small", "Regular")
                .build();
        simple.display();
        System.out.println("   Price: $" + simple.price());
    }
}