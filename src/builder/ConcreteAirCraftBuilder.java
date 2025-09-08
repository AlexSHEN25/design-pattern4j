package builder;

//StringBuilder,XML解析中，JDOM库中的类：DomBuilder，SaxBuilder
public class ConcreteAirCraftBuilder implements AirCraftBuilder {
    @Override
    public OrbitalModule buildOrbitalModule() {
        System.out.println("Building OrbitalModule");
        return new OrbitalModule("concrete orbital module");
    }

    @Override
    public Engine buildEngine() {
        System.out.println("Building Engine");
        return new Engine("concrete engine");
    }

    @Override
    public EscapeTower buildEscapeTower() {
        System.out.println("Building EscapeTower");
        return new EscapeTower("concrete escape tower");
    }
}
