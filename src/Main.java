import java.util.Scanner;

public class Main {

    // Рекурсивная сумма
    public static int sum(int[] arr, int n) {
        if (n == 0) return 0;
        return arr[n - 1] + sum(arr, n - 1);
    }

    // Рекурсивное заполнение массива (чтобы без циклов)
    public static void fillArray(int[] arr, int index, Scanner sc) {
        if (index == arr.length) return;
        arr[index] = sc.nextInt();
        fillArray(arr, index + 1, sc);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        fillArray(arr, 0, sc);

        int total = sum(arr, n);
        double average = (double) total / n;

        System.out.println(average);
    }
}





