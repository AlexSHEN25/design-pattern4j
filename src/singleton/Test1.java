package singleton;

/**
 * 单例模式测试类
 */
public class Test1 {

    public static void main(String[] args) {
        HungrySingleton s1 = HungrySingleton.getInstance();
        HungrySingleton s2 = HungrySingleton.getInstance();
        System.out.println(s1 == s2);

        LazySingleton s3 = LazySingleton.getInstance();
        LazySingleton s4 = LazySingleton.getInstance();
        System.out.println(s3 == s4);

        DoubleCheckLockSingleton s5 = DoubleCheckLockSingleton.getInstance();
        DoubleCheckLockSingleton s6 = DoubleCheckLockSingleton.getInstance();
        System.out.println(s5 == s6);

        StaticInnerClassSingleton s7 = StaticInnerClassSingleton.getInstance();
        StaticInnerClassSingleton s8 = StaticInnerClassSingleton.getInstance();
        System.out.println(s7 == s8);

        EnumSingleton s9 = EnumSingleton.INSTANCE;
        EnumSingleton s10 = EnumSingleton.INSTANCE;
        System.out.println(s9 == s10);

        SingletonDemo1 s11 = SingletonDemo1.getInstance();
        SingletonDemo1 s12 = SingletonDemo1.getInstance();
        System.out.println(s11 == s12);
    }
}
