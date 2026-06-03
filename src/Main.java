interface Engine {

    void start();
}

// Petrol Engine
class PetrolEngine implements Engine {

    public void start() {
        System.out.println("Petrol Engine Started");
    }
}

// Electric Engine
class ElectricEngine implements Engine {

    public void start() {
        System.out.println("Electric Engine Started");
    }
}

// Diesel Engine
class DieselEngine implements Engine {

    public void start() {
        System.out.println("Diesel Engine Started");
    }
}

// Music System Interface
interface MusicSystem {

    void playMusic();
}

// Sony Music System
class SonyMusicSystem implements MusicSystem {

    public void playMusic() {
        System.out.println("Sony Music System Playing Music");
    }
}

// Parent Class
class Vehicle {

    void vehicleType() {
        System.out.println("This is a Vehicle");
    }
}

// Child Class
class Car extends Vehicle {

    // Encapsulation
    private String brand;
    private int speed;

    // HAS-A Relationship
    Engine engine;
    MusicSystem musicSystem;

    // Constructor Injection
    Car(String brand, int speed, Engine engine, MusicSystem musicSystem) {

        this.brand = brand;
        this.speed = speed;
        this.engine = engine;
        this.musicSystem = musicSystem;
    }

    // Getter
    public String getBrand() {
        return brand;
    }

    // Setter with Validation
    public void setSpeed(int speed) {

        if (speed > 0) {
            this.speed = speed;
        } else {
            System.out.println("Invalid Speed");
        }
    }

    public int getSpeed() {
        return speed;
    }

    // Method Overriding
    @Override
    void vehicleType() {
        System.out.println("This is a Car");
    }

    void drive() {

        System.out.println("Car Brand: " + brand);

        System.out.println("Car Speed: " + speed);

        engine.start();

        musicSystem.playMusic();

        System.out.println("Car is Moving");
    }
}

// Another Child Class
class Bike extends Vehicle {

    private String bikeName;

    Bike(String bikeName) {
        this.bikeName = bikeName;
    }

    @Override
    void vehicleType() {
        System.out.println("This is a Bike");
    }

    void ride() {
        System.out.println(bikeName + " Bike is Riding");
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        // Polymorphism
        Engine engine = new ElectricEngine();

        MusicSystem music = new SonyMusicSystem();

        // Dependency Injection
        Car car = new Car("Tesla", 120, engine, music);

        car.vehicleType();

        car.drive();

        System.out.println();

        Bike bike = new Bike("Royal Enfield");

        bike.vehicleType();

        bike.ride();
    }
}