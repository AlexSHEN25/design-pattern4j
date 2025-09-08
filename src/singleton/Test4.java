package singleton;

import java.util.concurrent.CountDownLatch;

/**
 * 测试多线程环境下五种创建单例模式的效率
 */
public class Test4 {
    public static void main(String[] args) throws InterruptedException {
        int threadNum = 10;
        CountDownLatch countDownLatch = new CountDownLatch(threadNum);
        long start = System.currentTimeMillis();
        for (int i = 0; i < threadNum; i++) {
            new Thread(() -> {
                for (int j = 0; j < 1000000; j++) {
                    LazySingleton.getInstance();
//                    HungrySingleton.getInstance();
//                    DoubleCheckLockSingleton.getInstance();
//                    StaticInnerClassSingleton.getInstance();
//                    EnumSingleton instance = EnumSingleton.INSTANCE;
                }
                countDownLatch.countDown();
            }).start();
        }
        //main线程阻塞，直到计数器变为0才继续往下执行
        countDownLatch.await();
        long end = System.currentTimeMillis();
        System.out.println("总耗时=" + (end - start));
    }
}
