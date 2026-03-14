package task1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Type Java class full name:");
        String name = sc.nextLine();

        String result = ClassAnalyzer.analyze(name);

        System.out.println(result);
    }
}