package decorator;

public class Test {

    public static void main(String[] args) {
        Car car = new Car();
        car.move();
        System.out.println("-------增加飞行功能--------");
        FlyCar flyCar = new FlyCar(car);
        flyCar.move();
        System.out.println("-------增加水上游功能-------");
        WaterCar waterCar = new WaterCar(flyCar);
        waterCar.move();
        System.out.println("-------增加自动跑功能-------");
        AICar aicCar = new AICar(waterCar);
        aicCar.move();
    }
}
