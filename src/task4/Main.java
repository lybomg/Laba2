package task4;

import java.lang.reflect.Array;

public class Main {

    public static void main(String[] args) {

        // створення масивів
        Object arr1 = ArrayUtils.createArray(int.class, 2);
        System.out.println(ArrayUtils.arrayToString(arr1));

        Object arr2 = ArrayUtils.createArray(String.class, 3);
        System.out.println(ArrayUtils.arrayToString(arr2));

        Object arr3 = ArrayUtils.createArray(Double.class, 5);
        System.out.println(ArrayUtils.arrayToString(arr3));


        // створення матриці
        Object matrix = ArrayUtils.createMatrix(int.class, 3, 5);

        for (int i = 0; i < Array.getLength(matrix); i++) {
            Object row = Array.get(matrix, i);

            for (int j = 0; j < 5; j++) {
                Array.set(row, j, (i + 2) * 10 + j);
            }
        }

        System.out.println(ArrayUtils.arrayToString(matrix));


        // зміна розміру
        matrix = ArrayUtils.resizeMatrix(matrix, 4, 6);
        System.out.println(ArrayUtils.arrayToString(matrix));

        matrix = ArrayUtils.resizeMatrix(matrix, 3, 7);
        System.out.println(ArrayUtils.arrayToString(matrix));

        matrix = ArrayUtils.resizeMatrix(matrix, 2, 2);
        System.out.println(ArrayUtils.arrayToString(matrix));
    }
}