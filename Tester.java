
class Automobile {
    int modelYear;
    String brand;

    public Automobile(int modelYear, String brand) {
        this.modelYear = modelYear;
        this.brand = brand;
    }

    public void honk() {
        System.out.println(brand + " goes beep!");
    }

    public void accelerate() {
        System.out.println(brand + " is accelerating.");
    }

    public void stop() {
        System.out.println(brand + " stopped.");
    }

    public void reverse() {
        System.out.println(brand + " is reversing.");
    }

    @Override
    public String toString() {
        return modelYear + " " + brand;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Automobile)) return false;
        Automobile a = (Automobile) obj;
        return this.modelYear == a.modelYear && this.brand.equals(a.brand);
    }

    public int compareTo(Automobile a) {
        return this.modelYear - a.modelYear; 
    }
}


class Car extends Automobile {
    public Car(int modelYear, String brand) {
        super(modelYear, brand);
    }
}


class SportsCar extends Automobile {
    public SportsCar(int modelYear, String brand) {
        super(modelYear, brand);
    }

    @Override
    public void accelerate() {
        System.out.println(brand + " speeds up really fast!");
    }
}

class JunkCar extends Automobile {
    public JunkCar(int modelYear, String brand) {
        super(modelYear, brand);
    }

    @Override
    public void accelerate() {
        System.out.println(brand + " accelerating but stops.");
    }
}

public class Tester {
    public static void main(String[] args) {
        Automobile[] cars = {
            new Car(2010, "Toyota"),
            new SportsCar(2023, "Bugatti"),
            new JunkCar(1995, "Nissan")
        };

        for (Automobile a : cars) {
            System.out.println(a.toString());
            a.honk();
            a.accelerate();
            a.reverse();
            a.stop();
            System.out.println();
        }

        System.out.println("Compare Toyota vs Bugatti: " + cars[0].compareTo(cars[1]));
        System.out.println("Toyota equals Bugatti? " + cars[0].equals(cars[1]));
    }
}
