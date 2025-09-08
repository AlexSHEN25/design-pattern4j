package proxy.dynamic;

import proxy.RealStar;
import proxy.Star;

import java.lang.reflect.Proxy;

public class Test {

    public static void main(String[] args) {
        Star star = new RealStar();
        StarHandler handler = new StarHandler(star);
        Star proxy = (Star) Proxy.newProxyInstance(ClassLoader.getSystemClassLoader(), new Class[]{Star.class}, handler);
        proxy.bookTicket();
        proxy.sing();
        proxy.collectMoney();
    }
}
