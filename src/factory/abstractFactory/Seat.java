package factory.abstractFactory;

public interface Seat {

    void massage();
}
class LuxurySeat implements Seat {
    @Override
    public void massage() {
        System.out.println("luxury massage");
    }
}
class LowSeat implements Seat {
    @Override
    public void massage() {
        System.out.println("low massage");
    }
}
