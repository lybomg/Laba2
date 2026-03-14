package task4;

import java.lang.reflect.Array;

public class ArrayUtils {

    // створення 1D масиву
    public static Object createArray(Class<?> type, int size) {
        return Array.newInstance(type, size);
    }

    // створення матриці
    public static Object createMatrix(Class<?> type, int rows, int cols) {
        return Array.newInstance(type, rows, cols);
    }

    // зміна розміру 1D масиву
    public static Object resizeArray(Object array, int newSize) {

        int oldSize = Array.getLength(array);
        Class<?> type = array.getClass().getComponentType();

        Object newArray = Array.newInstance(type, newSize);

        System.arraycopy(array, 0, newArray, 0, Math.min(oldSize, newSize));

        return newArray;
    }

    // зміна розміру матриці
    public static Object resizeMatrix(Object matrix, int newRows, int newCols) {

        int oldRows = Array.getLength(matrix);
        int oldCols = Array.getLength(Array.get(matrix, 0));

        Class<?> type = matrix.getClass().getComponentType().getComponentType();

        Object newMatrix = Array.newInstance(type, newRows, newCols);

        for (int i = 0; i < Math.min(oldRows, newRows); i++) {

            Object oldRow = Array.get(matrix, i);
            Object newRow = Array.get(newMatrix, i);

            System.arraycopy(oldRow, 0, newRow, 0, Math.min(oldCols, newCols));
        }

        return newMatrix;
    }

    // універсальний метод перетворення масиву або матриці у рядок
    public static String arrayToString(Object array) {

        if (!array.getClass().isArray()) return "Not an array";

        int len = Array.getLength(array);

        StringBuilder sb = new StringBuilder();

        Class<?> type = array.getClass().getComponentType();
        sb.append(type.getTypeName()).append("[").append(len).append("] = {");

        for (int i = 0; i < len; i++) {

            Object elem = Array.get(array, i);

            if (elem != null && elem.getClass().isArray()) {
                sb.append(arrayToString(elem));
            } else {
                sb.append(elem);
            }

            if (i < len - 1) sb.append(", ");
        }

        sb.append("}");

        return sb.toString();
    }
}