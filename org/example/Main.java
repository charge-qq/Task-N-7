package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();

        String[] numbers = line.split(" ");
        int n = numbers.length;
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = Integer.parseInt(numbers[i]);
        }
        int answer = a[0];

        for (int i = 0; i < n; i++) {
            if (a[i] > answer) {
                answer = a[i];
            }

            for (int j = i + 1; j < n; j++) {
                int raznitca = a[j] - a[i];
                int summ = a[i] + a[j];
                int last_number = a[j];

                if (summ > answer) {
                    answer = summ;
                }

                for (int k = j + 1; k < n; k++) {
                    if (a[k] - last_number == raznitca) {
                        summ += a[k];
                        last_number = a[k];
                        if (summ > answer) {
                            answer = summ;
                        }
                    }
                }
            }
        }

        System.out.println(answer);

    }
}