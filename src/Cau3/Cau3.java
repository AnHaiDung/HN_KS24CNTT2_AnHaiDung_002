package Cau3;

import java.util.Scanner;

public class Cau3 {
    static boolean again(int[] re, int size, int value) {
        for (int i = 0; i < size; i++) {
            if (re[i] == value) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nhap so phan tu cua mang A : ");
        int n = input.nextInt();
        int[] A = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Phan tu thu"+i);
            A[i] = input.nextInt();
        }
        System.out.print("Nhap so phan tu cua mang B (m): ");
        int m = input.nextInt();
        int[] B = new int[m];
        for (int i = 0; i < m; i++) {
            System.out.println("Phan tu thu"+i);
            B[i] = input.nextInt();
        }
        int[] arr = new int[Math.min(n, m)];
        int size = 0;
        for (int i = 0; i < n; i++) {
            int value = A[i];
            boolean inB = false;
            for (int j = 0; j < m; j++) {
                if (B[j] == value) {
                    inB = true;
                    break;
                }
            }

            if (inB && !again( arr, size, value)) {
                arr[size] = value;
                size++;
            }
        }
        if (size == 0) {
            System.out.print("rong");
        } else {
            for (int i = 0; i < size; i++) {
                System.out.print( arr[i] + " ");
            }
        }
        System.out.println();
    }
}
