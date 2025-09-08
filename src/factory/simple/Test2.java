package factory.simple;

import factory.Car;

/**
 * 简单工厂
 */
public class Test2 {
    public static void main(String[] args) {
        Car car = CarFactory.createCar("audi");
        Car car2 = CarFactory.createCar("byd");
        car.run();
        car2.run();
    }
}
