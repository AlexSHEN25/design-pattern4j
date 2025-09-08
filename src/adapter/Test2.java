package adapter;

public class Test2 {

    public void test1(Target target) {
        target.handle();
    }

    public static void main(String[] args) {
        Test2 test = new Test2();
        Adaptee adaptee = new Adaptee();
        Target target = new Adapter2(adaptee);
        test.test1(target);
    }
}
