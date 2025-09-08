package singleton;

/**
 * 枚举方式实现单例
 * 没有延迟加载
 */
public enum EnumSingleton {

    INSTANCE;

    // 可以定义一些业务方法
    public void doSomething() {
        System.out.println("执行单例方法");
    }
}
