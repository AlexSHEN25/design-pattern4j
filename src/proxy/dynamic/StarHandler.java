package proxy.dynamic;

import proxy.Star;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class StarHandler implements InvocationHandler {
    private Star real;

    public StarHandler(Star real) {
        this.real = real;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        Object obj = null;
        if (method.getName().equals("sing")) {
            obj = method.invoke(real, args);
        }
        return obj;
    }
}
