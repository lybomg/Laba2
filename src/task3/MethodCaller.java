package task3;

import java.lang.reflect.Method;

public class MethodCaller {

    public static Object callMethod(Object obj, String methodName, Object... params)
            throws FunctionNotFoundException {

        Class<?> cls = obj.getClass();
        Method[] methods = cls.getMethods();

        for (Method m : methods) {

            if (m.getName().equals(methodName)
                    && m.getParameterCount() == params.length) {

                try {
                    return m.invoke(obj, params);
                } catch (Exception e) {
                    e.printStackTrace();
                }

            }
        }

        throw new FunctionNotFoundException("Метод не знайдено: " + methodName);
    }
}
