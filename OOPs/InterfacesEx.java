package OOPs;

interface Vehicle {
    void start();

    void move();

    void stop();
}

class Car implements Vehicle {
    public void start() {
        System.out.println("Car starts with a key.");
    }

    public void move() {
        System.out.println("Car is moving smoothly on the road.");
    }

    public void stop() {
        System.out.println("Car stops with hydraulic brakes.");
    }
}

class Bike implements Vehicle {
    public void start() {
        System.out.println("Bike starts with a kick or button.");
    }

    public void move() {
        System.out.println("Bike is racing on the road.");
    }

    public void stop() {
        System.out.println("Bike stops using disc brakes.");
    }
}

public class InterfacesEx {
    public static void main(String[] args) {
        Vehicle myCar = new Car();
        Vehicle myBike = new Bike();

        myCar.start();
        myCar.move();
        myCar.stop();

        System.out.println();

        myBike.start();
        myBike.move();
        myBike.stop();
    }
}
