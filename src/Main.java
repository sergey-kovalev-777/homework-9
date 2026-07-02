//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("\nHomework 9");

        System.out.println("\nЗадача 1");

        int[] inputArray1 = {15000, 22000, 18500, 25000, 17000};

        float[] outputArray1 = new float[4];

        float sum = 0f;
        float max = Float.MIN_VALUE;
        float min = Float.MAX_VALUE;

        for (int payment : inputArray1) {
             sum += payment;

            if (payment > max) {
                max = payment;
            }

            if (payment < min) {
                min = payment;
            }
        }

        float average = sum / inputArray1.length;

        outputArray1[0] = sum;
        outputArray1[1] = max;
        outputArray1[2] = min;
        outputArray1[3] = average;

        System.out.print("inputArray1: [");
        for (int i = 0; i < inputArray1.length; i++) {
            System.out.print(inputArray1[i]);
            if (i < inputArray1.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

        System.out.print("outputArray1: [");
        for (int i = 0; i < outputArray1.length; i++) {
            System.out.printf("%.2f", outputArray1[i]);
            if (i < outputArray1.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

        System.out.println("\nЗадача 2");

        int[] inputArray2 = {45000, 60000, 52000, 75000, 48000};

        float[] outputArray2 = new float[inputArray2.length];

        final float TAX_RATE = 0.13f;

        int index = 0;
        for (int payment : inputArray2) {
            outputArray2[index] = payment * TAX_RATE;
            index++;
        }

        System.out.print("inputArray2: [");
        for (int i = 0; i < inputArray2.length; i++) {
            System.out.print(inputArray2[i]);
            if (i < inputArray2.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

        System.out.print("outputArray2 (налог 13 %): [");
        for (int i = 0; i < outputArray2.length; i++) {
            System.out.printf("%.2f", outputArray2[i]);
            if (i < outputArray2.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

        System.out.println("\nЗадача 3");

        int[] inputArray3 = {4500, 6200, 3800, 7500, 5100};

        boolean[] outputArray3 = new boolean[inputArray3.length];

        // Пороговое значение для бонуса
        final int THRESHOLD = 5000;

        int position = 0;
        for (int bonus : inputArray3) {
            outputArray3[position] = bonus > THRESHOLD;
            position++;
        }

        System.out.print("inputArray3: [");
        for (int i = 0; i < inputArray3.length; i++) {
            System.out.print(inputArray3[i]);
            if (i < inputArray3.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

        System.out.print("outputArray3 (бонус > 5000 руб.): [");
        for (int i = 0; i < outputArray3.length; i++) {
            System.out.print(outputArray3[i]);
            if (i < outputArray3.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

        System.out.println("\nЗадача 4");

        int[] inputArray4 = {15000, 22000, -500, 18000, 20000};

        boolean[] outputArray4 = new boolean[1];

        boolean hasNoDelinquencies = true;

        for (int balance : inputArray4) {
            if (balance < 0) {
                hasNoDelinquencies = false;
                break;
            }
        }

        outputArray4[0] = hasNoDelinquencies;

        System.out.print("inputArray4: [");
        for (int i = 0; i < inputArray4.length; i++) {
            System.out.print(inputArray4[i]);
            if (i < inputArray4.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

        System.out.print("outputArray4 (нет просрочек?): [");
        System.out.print(outputArray4[0]);
        System.out.println("]");

        System.out.println("\nЗадача 5");

        int[] inputArray5 = {15000, -2000, 8500, 0, 12000};

        int[] outputArray5 = new int[1];

        int profitableMonthsCount = 0;

        for (int monthlyProfit : inputArray5) {
            if (monthlyProfit > 0) {
                profitableMonthsCount++;
            }
        }

        outputArray5[0] = profitableMonthsCount;

        System.out.print("inputArray5: [");
        for (int i = 0; i < inputArray5.length; i++) {
            System.out.print(inputArray5[i]);
            if (i < inputArray5.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

        System.out.print("outputArray5 (количество рентабельных месяцев): [");
        System.out.print(outputArray5[0]);
        System.out.println("]");
    }
}
