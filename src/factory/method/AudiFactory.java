package factory.method;

import factory.Audi;
import factory.Car;

public class AudiFactory implements CarFactory {
    @Override
    public Car createCar() {
        return new Audi();
    }
}
