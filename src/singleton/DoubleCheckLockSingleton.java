package singleton;

/**
 * 双重检查锁单例
 */
public class DoubleCheckLockSingleton {
    private static DoubleCheckLockSingleton instance = null;

    private DoubleCheckLockSingleton() {
    }

    public static DoubleCheckLockSingleton getInstance() {
        if (instance == null) {
            DoubleCheckLockSingleton sc;
            synchronized (DoubleCheckLockSingleton.class) {
                sc = instance;
                if (sc == null) {
                    synchronized (DoubleCheckLockSingleton.class) {
                        if (sc == null) {
                            sc = new DoubleCheckLockSingleton();
                        }
                    }
                    instance = sc;
                }
            }
        }
        return instance;
    }
}
