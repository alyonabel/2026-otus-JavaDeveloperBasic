package ru.otus.java.hw22;

import java.util.Arrays;

public class ChangingArray {

    public int[] changeArray(int[] array) {
        int indexLast = 0;
        if (array == null) return null;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == 1)
                indexLast = i;
        }
        if (array[indexLast] != 1)
            throw new RuntimeException();
        return Arrays.copyOfRange(array, indexLast + 1, array.length);
    }

    public boolean checkArray(int[] array) {
        if (array == null) return false;
        boolean result1 = false;
        boolean result2 = false;

        for (int j : array) {
            if (j == 1) {
                result1 = true;
            } else if (j == 2) {
                result2 = true;
            } else return false;
        }
        return result1 && result2;
    }
}


