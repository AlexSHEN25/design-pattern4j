package factory.abstractFactory;

public interface Tyre{

    void revolve();
}
class LuxuryTyre implements Tyre{
    @Override
    public void revolve() {
        System.out.println("revolve luxury");
    }
}
class LowTyre implements Tyre{
    @Override
    public void revolve() {
        System.out.println("revolve low");
    }
}
