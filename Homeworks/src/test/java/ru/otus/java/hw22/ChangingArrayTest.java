package ru.otus.java.hw22;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;


public class ChangingArrayTest {

   private ChangingArray changingArray;

    @Before
    public void setUp() {
        System.out.println("Тест запущен");
    }

    @After
    public void tearDown() {
        System.out.println("Тест завершён");
    }

    @Test
    public void check1() {
       changingArray = new ChangingArray();
        int[] newArr = {1, 2, 1, 2, 2};
       changingArray.changeArray(newArr);
       assertEquals(2, changingArray.changeArray(newArr)[0]);
       assertEquals(2, changingArray.changeArray(newArr)[1]);
    }

    @Test
    public void check2() {
        changingArray = new ChangingArray();
        int[] newArr = {2, 2, 2, 2};
        assertThrows(RuntimeException.class,()->changingArray.changeArray(newArr));
    }

    @Test
    public void check3() {
        changingArray = new ChangingArray();
        int[] newArr = {2, 1, 1, 1};
        assertTrue(changingArray.checkArray(newArr));
    }

    @Test
    public void check4() {
        changingArray = new ChangingArray();
        int[] newArr = {3, 1, 1, 1};
        assertFalse(changingArray.checkArray(newArr));
    }

}