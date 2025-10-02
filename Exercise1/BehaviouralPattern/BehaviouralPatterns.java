
import java.util.*;



interface Observer {
    void update(float temp, float humidity);
}

class WeatherStation {
    private List<Observer> observers = new ArrayList<>();
    private float temperature, humidity;
    
    void addObserver(Observer o) { observers.add(o); }
    void removeObserver(Observer o) { observers.remove(o); }
    
    void setWeather(float temp, float humidity) {
        this.temperature = temp;
        this.humidity = humidity;
        notifyObservers();
    }
    
    void notifyObservers() {
        for (Observer o : observers) o.update(temperature, humidity);
    }
}

class PhoneDisplay implements Observer {
    private String name;
    PhoneDisplay(String name) { this.name = name; }
    
    public void update(float temp, float humidity) {
        System.out.println("📱 " + name + "'s Phone: " + temp + "°C, " + humidity + "% humidity");
    }
}

class TVDisplay implements Observer {
    public void update(float temp, float humidity) {
        System.out.println("📺 TV Display: Temperature " + temp + "°C, Humidity " + humidity + "%");
    }
}

// ==================== STRATEGY PATTERN ====================
// Use Case: E-commerce Payment System

interface PaymentStrategy {
    void pay(double amount);
}

class CreditCard implements PaymentStrategy {
    private String cardNo;
    CreditCard(String cardNo) { this.cardNo = cardNo; }
    
    public void pay(double amount) {
        System.out.println("💳 Paid $" + amount + " using Credit Card ending " + cardNo.substring(12));
    }
}

class PayPal implements PaymentStrategy {
    private String email;
    PayPal(String email) { this.email = email; }
    
    public void pay(double amount) {
        System.out.println("🅿️ Paid $" + amount + " using PayPal: " + email);
    }
}

class Bitcoin implements PaymentStrategy {
    private String wallet;
    Bitcoin(String wallet) { this.wallet = wallet; }
    
    public void pay(double amount) {
        System.out.println("₿ Paid $" + amount + " using Bitcoin wallet: " + wallet.substring(0, 10) + "...");
    }
}

class ShoppingCart {
    private PaymentStrategy paymentStrategy;
    
    void setPayment(PaymentStrategy strategy) { this.paymentStrategy = strategy; }
    
    void checkout(double amount) {
        if (paymentStrategy == null) {
            System.out.println("❌ No payment method selected!");
        } else {
            paymentStrategy.pay(amount);
        }
    }
}

// ==================== MAIN DEMO ====================
public class BehaviouralPatterns {
    public static void main(String[] args) {
        System.out.println("========== BEHAVIOURAL DESIGN PATTERNS ==========\n");
        
        // OBSERVER PATTERN DEMO
        System.out.println("--- 1. OBSERVER PATTERN: Weather Station ---");
        WeatherStation station = new WeatherStation();
        station.addObserver(new PhoneDisplay("John"));
        station.addObserver(new PhoneDisplay("Sarah"));
        station.addObserver(new TVDisplay());
        
        System.out.println("\nWeather Update 1:");
        station.setWeather(25.5f, 65.0f);
        
        System.out.println("\nWeather Update 2:");
        station.setWeather(30.2f, 80.0f);
        
        // STRATEGY PATTERN DEMO
        System.out.println("\n\n--- 2. STRATEGY PATTERN: Payment System ---");
        ShoppingCart cart = new ShoppingCart();
        
        System.out.println("\nOrder 1:");
        cart.setPayment(new CreditCard("1234567890123456"));
        cart.checkout(299.99);
        
        System.out.println("\nOrder 2:");
        cart.setPayment(new PayPal("user@email.com"));
        cart.checkout(149.50);
        
        System.out.println("\nOrder 3:");
        cart.setPayment(new Bitcoin("1A2B3C4D5E6F7G8H9I0J"));
        cart.checkout(499.99);
    }
}
     