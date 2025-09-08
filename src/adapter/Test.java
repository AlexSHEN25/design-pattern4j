package adapter;

public class Test {

    public void test1(Target target) {
        target.handle();
    }

    public static void main(String[] args) {
        Test test = new Test();
        Target target = new Adapter();
        test.test1(target);
    }
}
