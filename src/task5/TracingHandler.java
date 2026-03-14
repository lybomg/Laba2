package task5;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;

public class TracingHandler implements InvocationHandler {

    private Object obj;

    public TracingHandler(Object obj) {
        this.obj = obj;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {

        System.out.println("Method: " + method.getName());
        System.out.println("Parameters: " + Arrays.toString(args));

        Object result = method.invoke(obj, args);

        System.out.println("Result: " + result);

        return result;
    }
}