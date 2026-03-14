package task5;

import java.lang.reflect.Proxy;

public class Main {

    public static void main(String[] args) {

        Evaluatable f1 = new ExpSinFunction(2.5);
        Evaluatable f2 = new SquareFunction();

        // proxy для profiling
        Evaluatable profilingProxy = (Evaluatable) Proxy.newProxyInstance(
                Evaluatable.class.getClassLoader(),
                new Class[]{Evaluatable.class},
                new ProfilingHandler(f1)
        );

        // proxy для tracing
        Evaluatable tracingProxy = (Evaluatable) Proxy.newProxyInstance(
                Evaluatable.class.getClassLoader(),
                new Class[]{Evaluatable.class},
                new TracingHandler(f2)
        );

        double x = 1.0;

        System.out.println("Profiling function:");
        double res1 = profilingProxy.evalf(x);
        System.out.println("Result = " + res1);

        System.out.println();

        System.out.println("Tracing function:");
        double res2 = tracingProxy.evalf(x);
        System.out.println("Result = " + res2);
    }
}