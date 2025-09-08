package factory.simple;

import factory.Audi;
import factory.Byd;
import factory.Car;

public class CarFactory2 {

    public static Car createAudi() {
        return new Audi();
    }

    public static Car createByd() {
        return new Byd();
    }
}
