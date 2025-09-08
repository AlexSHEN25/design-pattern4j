package builder;

public class ConcreteAirCraftDecorator implements AirCraftDecorator {

    private AirCraftBuilder builder;

    public ConcreteAirCraftDecorator(AirCraftBuilder builder) {
        this.builder = builder;
    }

    @Override
    public AirCraft decorateAirCraft() {
        Engine e = builder.buildEngine();
        OrbitalModule o = builder.buildOrbitalModule();
        EscapeTower escapeTower = builder.buildEscapeTower();
        //装配成飞船对象
        AirCraft craft = new AirCraft();
        craft.setEngine(e);
        craft.setOrbitalModule(o);
        craft.setEscapeTower(escapeTower);
        return craft;
    }
}
