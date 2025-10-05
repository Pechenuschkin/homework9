import java.util.Arrays;


public class Main {
    public static void main(String[] args) {
// Task # 1
        System.out.println(" Task # 1 ");
        int[] inputArray1 = new int[5];
        inputArray1[0] = 25000;
        inputArray1[1] = 23000;
        inputArray1[2] = 27000;
        inputArray1[3] = 23500;
        inputArray1[4] = 25500;
        int[] outputArray1 = new int[4];
// Сумма выплат
        int sum = 0;
        for (int i : inputArray1) {
            sum += i;
            outputArray1[0] = sum;
        }
// Максимальная выплата
        int max = inputArray1[0];
        for (int i : inputArray1) {
            if (i > max) {
                max = i;
                outputArray1[1] = max;
            }
        }
// Минимальная выплата
        int min = inputArray1[0];
        for (int i : inputArray1) {
            if (min > i) {
                min = i;
                outputArray1[2] = min;
            }
        }
// Среднее значение
        int sum1 = 0;
        int arrSize = inputArray1.length;
        for (int i : inputArray1) {
            sum1 += i;
        }
        outputArray1[3] = sum1 / arrSize;
        System.out.println(Arrays.toString(inputArray1));
        System.out.println(Arrays.toString(outputArray1));

        // Task # 2
        System.out.println();
        System.out.println(" Task # 2 ");
        int[] inputArray2 = new int[5];
        inputArray2[0] = 25000;
        inputArray2[1] = 23000;
        inputArray2[2] = 27000;
        inputArray2[3] = 23500;
        inputArray2[4] = 25500;
        float[] outputArray2 = new float[5];
        float tax = 0.13f;
        int j = 0;
        for (int i : inputArray2) {
            outputArray2[j] = i * tax;
            j++;
        }
        System.out.println(Arrays.toString(outputArray2));
        System.out.println(Arrays.toString(inputArray2));

        // Task # 3
        System.out.println();
        System.out.println(" Task # 3 ");
        int[] inputArray3 = new int[5];
        inputArray3[0] = 5000;
        inputArray3[1] = 3000;
        inputArray3[2] = 4000;
        inputArray3[3] = 7000;
        inputArray3[4] = 5500;
        int[] outputArray3 = new int[5];
        int bonuses = 5000;
        int l = 0;
        int p = outputArray3.length - 1;
        for (int i : inputArray3) {
            if (i >= bonuses) {
                outputArray3[l] = i;
                l++;
            } else {
                outputArray3[p] = i;
                p--;
            }
        }
        System.out.println(Arrays.toString(inputArray3));
        System.out.println(Arrays.toString(outputArray3));

        // Task # 4
        System.out.println();
        System.out.println(" Task # 4 ");
        int[] inputArray4 = new int[5];
        inputArray4[0] = 5000;
        inputArray4[1] = 4000;
        inputArray4[2] = 3000;
        inputArray4[3] = 7000;
        inputArray4[4] = 5500;
        int[] outputArray4 = {3100, 3100, 3100, 3100, 3100};
        int remains;
        int k = 0;
        for (int i : inputArray4) {
            remains = i - outputArray4[k];
            k++;
            if (remains < 0) {
                System.out.println(" Баланс отрицательный ");
                break;
            }
        }
        System.out.println(Arrays.toString(inputArray4));
        System.out.println(Arrays.toString(outputArray4));

        // Task # 5
        System.out.println();
        System.out.println(" Task # 5 ");
        int[] inputArray5 = new int[5];
        inputArray5[0] = 5000;
        inputArray5[1] = -3000;
        inputArray5[2] = -1000;
        inputArray5[3] = 7000;
        inputArray5[4] = 5500;
        int[] outputArray5 = new int[1];
        int d = 0;
        for (int i : inputArray5) {
            if (i < 0) {
                outputArray5[d]++;
            }
        }
        System.out.println(Arrays.toString(inputArray5));
        System.out.println(Arrays.toString(outputArray5));
    }
}
