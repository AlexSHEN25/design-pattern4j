package singleton;

import java.lang.reflect.Constructor;

/**
 * 通过反射破解单例测试
 */
public class Test2 {

    public static void main(String[] args) throws Exception {
        SingletonDemo1 s1 = SingletonDemo1.getInstance();
        SingletonDemo1 s2 = SingletonDemo1.getInstance();
        System.out.println("s1 = " + s1);
        System.out.println("s2 = " + s2);
        System.out.println(s1 == s2);

        //通过反射方式直接调用私有构造器破解懒汉单例模式
        Class<SingletonDemo1> clazz = (Class<SingletonDemo1>) Class.forName("singleton.SingletonDemo1");
        Constructor<SingletonDemo1> constructor = clazz.getDeclaredConstructor(null);
        constructor.setAccessible(true);
        SingletonDemo1 s3 = constructor.newInstance();
        SingletonDemo1 s4 = constructor.newInstance();
        System.out.println("s3=" + s3);
        System.out.println("s4=" + s4);
        System.out.println(s3 == s4);
    }
}
