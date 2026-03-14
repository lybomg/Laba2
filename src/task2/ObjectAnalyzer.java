package task2;

import java.lang.reflect.*;

public class ObjectAnalyzer {

    public static void analyze(Object obj) {

        Class<?> cls = obj.getClass();
        System.out.println("Реальний тип об'єкта: " + cls.getName());
        System.out.println("\nПоля об'єкта:");
        Field[] fields = cls.getDeclaredFields();

        for (Field f : fields) {
            try {
                f.setAccessible(true);

                System.out.println(
                        f.getType().getSimpleName() + " "
                                + f.getName()
                                + " = "
                                + f.get(obj)
                );

            } catch (Exception e) {
                System.out.println("Помилка доступу до поля");
            }
        }
    }

    public static Method[] printPublicMethods(Object obj) {

        Class<?> cls = obj.getClass();
        Method[] methods = cls.getDeclaredMethods();
        System.out.println("\nСписок відкритих методів:");

        int i = 1;

        for (Method m : methods) {
            System.out.println(i + ") " + m);
            i++;
        }
        return methods;
    }

    public static void invokeMethod(Object obj, Method m) {

        try {
            if (m.getParameterCount() == 0) {
                Object result = m.invoke(obj);
                if (result != null)
                    System.out.println("Результат: " + result);

            } else {
                System.out.println("Метод має параметри!");
            }

        } catch (Exception e) {
            System.out.println("Помилка виклику методу");

        }
    }
}
