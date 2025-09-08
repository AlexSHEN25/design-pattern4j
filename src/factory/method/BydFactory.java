package factory.method;

import factory.Byd;
import factory.Car;

public class BydFactory implements CarFactory {
    @Override
    public Car createCar() {
        return new Byd();
    }
}
