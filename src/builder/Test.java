package builder;

public class Test {
    public static void main(String[] args) {
        AirCraftDecorator decorator = new ConcreteAirCraftDecorator(new ConcreteAirCraftBuilder());
        AirCraft craft = decorator.decorateAirCraft();
        System.out.println(craft.getEngine().getName());
        craft.launch();
    }
}
