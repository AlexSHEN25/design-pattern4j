package factory.simple;

import factory.Audi;
import factory.Byd;
import factory.Car;

public class Test {
    public static void main(String[] args) {
        Car car = new Audi();
        Car car2 = new Byd();
        car.run();
        car2.run();
    }
}
