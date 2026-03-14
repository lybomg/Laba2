package task2;

import java.lang.reflect.Method;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Person obj = new Person();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n Поточний стан об'єкта");
            ObjectAnalyzer.analyze(obj);

            Method[] methods = ObjectAnalyzer.printPublicMethods(obj);
            System.out.println("0) Вихід");
            System.out.println("\nВведіть номер методу:");

            int index = sc.nextInt();
            if (index == 0) break;

            if (index > 0 && index <= methods.length) {
                ObjectAnalyzer.invokeMethod(obj, methods[index - 1]);
            } else {
                System.out.println("Невірний номер!");
            }
        }
    }
}