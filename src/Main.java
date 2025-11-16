import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        //case №1

        int[] numbers = new int[3];
        numbers[0] = 1;
        numbers[1] = 2;
        numbers[2] = 3;

        double[] decimal = {1.57, 7.654, 9.986};

        boolean[] yesOrNo = {true, false};

        //case №2

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1){
                System.out.print(", ");
            }
        }

        System.out.println();

        for (int i = 0; i < decimal.length; i++) {
            System.out.print(decimal[i]);
            if (i < decimal.length - 1){
                System.out.print(", ");
            }
        }

        System.out.println();

        for (int i = 0; i < yesOrNo.length; i++) {
            System.out.print(yesOrNo[i]);
            if (i < yesOrNo.length - 1){
                System.out.print(", ");
            }
        }
        System.out.println('\n');

        //case №3

        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.print(numbers[i]);
            if (i < numbers.length && i != 0) { // проверяем, чтобы позиция в массиве была не 0 и не за пределами массива, иначе в конце будет запятая
                System.out.print(", ");
            }
        }
        System.out.println('\n');

        for (int i = decimal.length - 1; i >= 0; i--) {
            System.out.print(decimal[i]);
            if (i < decimal.length && i != 0) {
                System.out.print(", ");
            }
        }
        System.out.println('\n');

        for (int i = yesOrNo.length - 1; i >= 0; i--) {
            System.out.print(yesOrNo[i]);
            if (i < yesOrNo.length && i != 0) {
                System.out.print(", ");
            }
        }
        System.out.println('\n');

        //case №4

        for (int i = 0; i < numbers.length; i++) {

            if (i % 2 != 0){
                numbers[i] = numbers[i] + 1;
            }
            System.out.print(numbers[i]);
            if (i <numbers.length - 1){
                System.out.print(", ");
            }
        }
    }

}