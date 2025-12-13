import java.util.Arrays;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        //Task 1
        //Использовал классы-обёртки, что бы проще было выполнить 3е задание.
        Integer[] arrayInt = new Integer[]{1, 2, 3};
        Double[] arrayDouble = {1.57, 7.654, 9.986};
        Integer[] arrayRandom = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        //Task 2
        System.out.println(Arrays.toString(arrayInt));
        System.out.println(Arrays.toString(arrayDouble));
        System.out.println(Arrays.toString(arrayRandom));
        //Task 3
        Arrays.sort(arrayInt, Collections.reverseOrder());
        System.out.println(Arrays.toString(arrayInt));
        Arrays.sort(arrayDouble, Collections.reverseOrder());
        System.out.println(Arrays.toString(arrayDouble));
        Arrays.sort(arrayRandom, Collections.reverseOrder());
        System.out.println(Arrays.toString(arrayRandom));
        //Task 4
        //Сейчас отрабатывает с перевёрнутыми массивами, это же не критично,
        // выполнил в соответствии с условием, работает с любым целочисленным массивом.
        // Но если надо, могу обратно привести к исходному. Но по условиям же проходит)))
        Integer[] anyArray = arrayInt;
        for (int i = 0; i < anyArray.length; i++) {
            if (anyArray[i] % 2 != 0) {
                System.out.println(anyArray[i] + 1);
            }
        }

    }
}