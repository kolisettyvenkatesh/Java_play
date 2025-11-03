package lib.CoreJavaPackage2;

public class Car {
    private boolean engine = true;
    private int cylinders;
    private String name;
    private int wheels = 4;

    public Car(int cylinders, String name) {
        this.cylinders = cylinders;
        this.name = name;
    }

    public String startEngine() {
        return "Car's Engine is Starting";
    }

    public String accelerate() {
        return "Car is Accelerating";
    }

    public String brake() {
        return "Car is Braking";
    }

    public int getCylinders() {
        return cylinders;
    }

    public String getName() {
        return name;
    }
}

class Mitsubishi extends Car {

    public Mitsubishi(int cylinders, String name) {
        super(cylinders, name);
    }

}

class Holden extends Car {
    public Holden(int cylinders, String name) {
        super(cylinders, name);
    }

    public String startEngine() {
        return "Ford's Engine is Starting";
    }

    @Override
    public String accelerate() {
        super.accelerate();
        return null;
    }

    @Override
    public String brake() {
        super.brake();
        return null;

    }
}

class Ford extends Car {
    public Ford(int cylinders, String name) {
        super(cylinders, name);
    }

    @Override
    public String startEngine() {
        return "Ford's Engine is Starting";
    }

    @Override
    public String accelerate() {
        super.accelerate();
        return null;
    }

    @Override
    public String brake() {
        super.brake();
        return null;

    }
}
