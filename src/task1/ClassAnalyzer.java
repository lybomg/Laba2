package task1;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class ClassAnalyzer {

    public static String analyze(String className) {
        try {
            Class<?> cls = Class.forName(className);
            return analyze(cls);
        } catch (ClassNotFoundException e) {
            return "Клас не знайдено";
        }
    }

    public static String analyze(Class<?> cls) {

        StringBuilder sb = new StringBuilder();

        Package p = cls.getPackage();
        if (p != null) {
            sb.append("package ").append(p.getName()).append(";\n\n");
        }

        sb.append(Modifier.toString(cls.getModifiers())).append(" ");

        if (cls.isInterface())
            sb.append("interface ");
        else
            sb.append("class ");

        sb.append(cls.getSimpleName()).append(" ");

        Class<?> superClass = cls.getSuperclass();
        if (superClass != null) {
            sb.append("extends ").append(superClass.getSimpleName()).append(" ");
        }

        Class<?>[] interfaces = cls.getInterfaces();
        if (interfaces.length > 0) {
            sb.append("implements ");
            for (int i = 0; i < interfaces.length; i++) {
                sb.append(interfaces[i].getSimpleName());
                if (i < interfaces.length - 1)
                    sb.append(", ");
            }
        }

        sb.append(" {\n\n");

        // Поля
        sb.append("// Fields\n");
        Field[] fields = cls.getDeclaredFields();
        for (Field f : fields) {
            sb.append("  ")
                    .append(Modifier.toString(f.getModifiers()))
                    .append(" ")
                    .append(f.getType().getSimpleName())
                    .append(" ")
                    .append(f.getName())
                    .append(";\n");
        }

        // Конструктори
        sb.append("\n// Constructors\n");
        Constructor<?>[] constructors = cls.getDeclaredConstructors();

        for (Constructor<?> c : constructors) {
            sb.append("  ")
                    .append(Modifier.toString(c.getModifiers()))
                    .append(" ")
                    .append(cls.getSimpleName())
                    .append("(");

            Class<?>[] params = c.getParameterTypes();
            for (int i = 0; i < params.length; i++) {
                sb.append(params[i].getSimpleName())
                        .append(" par")
                        .append(i);
                if (i < params.length - 1)
                    sb.append(", ");
            }

            sb.append(");\n");
        }

        // Методи
        sb.append("\n// Methods\n");
        Method[] methods = cls.getDeclaredMethods();

        for (Method m : methods) {
            sb.append("  ")
                    .append(Modifier.toString(m.getModifiers()))
                    .append(" ")
                    .append(m.getReturnType().getSimpleName())
                    .append(" ")
                    .append(m.getName())
                    .append("(");

            Class<?>[] params = m.getParameterTypes();

            for (int i = 0; i < params.length; i++) {
                sb.append(params[i].getSimpleName())
                        .append(" par")
                        .append(i);
                if (i < params.length - 1)
                    sb.append(", ");
            }

            sb.append(");\n");
        }

        sb.append("\n}");

        return sb.toString();
    }
}