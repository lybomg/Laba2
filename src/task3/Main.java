package task3;

public class Main {

    public static void main(String[] args) {

        try {

            TestClass obj = new TestClass();

            System.out.println(obj);

            Object result1 = MethodCaller.callMethod(obj, "func", 1.0);

            System.out.println("Типи: [double], значення: [1]");
            System.out.println("    Результат виклику: " + result1);


            Object result2 = MethodCaller.callMethod(obj, "func", 1.0, 1);

            System.out.println("Типи: [double, int], значення: [1, 1]");
            System.out.println("    Результат виклику: " + result2);
            // виклик методу якого немає
            MethodCaller.callMethod(obj, "testMethod", 5);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

}
