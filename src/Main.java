import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
//Task 1
        //Использовал классы-обёртки, что бы проще было выполнить 3е задание.
        int[] arrayInt = new int[]{1, 2, 3};
        double[] arrayDouble = {1.57, 7.654, 9.986};
        int[] arrayRandom = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        //Task 2

        System.out.println(Arrays.toString(arrayInt));
        System.out.println(Arrays.toString(arrayDouble));
        System.out.println(Arrays.toString(arrayRandom));
        //Task 3

        for (int i = arrayInt.length - 1; i >= 0; i--) {
            System.out.print(arrayInt[i]);
            if (i > 0) {
                System.out.print(", ");
            } else if (i == 0) {
                System.out.println("");
            }

        }
        for (int i = arrayDouble.length - 1; i >= 0.0; i--) {
            System.out.print(arrayDouble[i]);
            if (i > 0) {
                System.out.print(", ");
            } else if (i == 0) {
                System.out.println("");
            }

        }
        for (int i = arrayRandom.length - 1; i >= 0; i--) {
            System.out.print(arrayRandom[i]);
            if (i > 0) {
                System.out.print(", ");
            } else if (i == 0) {
                System.out.println("");
            }
        }
        //Task 4
        //Сейчас отрабатывает с перевёрнутыми массивами, это же не критично,
        // выполнил в соответствии с условием, работает с любым целочисленным массивом.
        // Но если надо, могу обратно привести к исходному. Но по условиям же проходит)))
        int[] anyArray = arrayInt;
        for (int i = 0; i < anyArray.length; i++) {
            if (anyArray[i] % 2 != 0) {
                System.out.println(anyArray[i] + 1);
            }
        }

    }
}