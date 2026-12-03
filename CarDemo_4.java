package LabExp;
class Car {
    String model;
    String color;

    public void start() {
        System.out.println(model + " (" + color + ") has started.");
        
    }

    public void stop() {
        System.out.println(model + " (" + color + ") has stopped.");
        
    }
}

public class CarDemo_4 {
    public static void main(String[] args) {
        // Test 1: Normal start then stop
        Car c1 = new Car();
        c1.model = "\n  Tesla Model 3";
        c1.color = "Red";
        c1.start();
        c1.stop();
        

        // Test 2: Default uninitialized attribute values
        Car defaultCar = new Car(  );
        defaultCar.start();
        

        // Test 3 & 4: Different attributes and multiple independent objects
        Car c2 = new Car();
        c2.model = "  Honda Civic";
        c2.color = "Blue";
        Car bmw = new Car();
        bmw.model = "  BMW X5";
        bmw.color = "Black";
        Car audi = new Car();
        audi.model = "  Audi A4";
        audi.color = "White";
        c2.start();
        bmw.start();
        audi.start();
        
        

        // Test 5 & 6: Independent start() only and stop() only
        Car swift = new Car();
        swift.model = "  Maruti Swift";
        swift.color = "Grey";
        swift.start();

        Car creta = new Car();
        creta.model = "  Hyundai Creta";
        creta.color = "Silver";
        creta.stop();
        

        // Test 7: Modify attribute after creation
        Car seltos = new Car();
        seltos.model = "Kia Seltos";
        seltos.color = "Red";
        seltos.start();
        seltos.color = "Blue";
        seltos.start();
        

        // Test 8: Empty string attributes
        Car emptyCar = new Car();
        emptyCar.model = "";
        emptyCar.color = "";
        emptyCar.start();


        // Test 9 & 10: Repeated and sequential method calls
        c1.start();
        c1.stop();
        c1.start();
        c1.stop();
        c1.start();
        System.out.println("  +==================================+");
        System.out.printf("  | %-32s |\n", "Name: Kamalesh S");
        System.out.printf("  | %-32s |\n", "Reg no: 2117250020182");
        System.out.println("  +==================================+");
    }
}
