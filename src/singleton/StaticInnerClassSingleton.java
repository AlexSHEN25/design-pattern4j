package singleton;

/**
 * 静态内部类实现单例
 * 懒加载方式，线程安全
 */
public class StaticInnerClassSingleton {
    private static class StaticInnerSingletonInstance {
        private static final StaticInnerClassSingleton instance = new StaticInnerClassSingleton();
    }

    private StaticInnerClassSingleton() {
    }

    public static StaticInnerClassSingleton getInstance() {
        return StaticInnerSingletonInstance.instance;
    }
}
