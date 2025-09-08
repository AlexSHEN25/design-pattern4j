package singleton;

import java.io.Serializable;

/**
 * 测试懒汉式单例模式（防止反射和反序列化漏洞）
 */
public class SingletonDemo1 implements Serializable {
    private static SingletonDemo1 instance;

    private SingletonDemo1() {
        //防止反射通过构造器创建实例
        if (instance != null) {
            throw new RuntimeException();
        }
    }

    public static synchronized SingletonDemo1 getInstance() {
        if (instance == null) {
            instance = new SingletonDemo1();
        }
        return instance;
    }

    //反序列化时，如果定义了该方法则直接返回此方法指定的对象，而不需要单独再创建新对象
    private Object readResolve() {
        return instance;
    }
}
