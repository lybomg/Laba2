package task5;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class ProfilingHandler implements InvocationHandler {

    private Object obj;

    public ProfilingHandler(Object obj) {
        this.obj = obj;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {

        long start = System.nanoTime();

        Object result = method.invoke(obj, args);

        long end = System.nanoTime();

        System.out.println("Time of method " + method.getName() + ": " + (end - start) + " ns");

        return result;
    }
}