package Cau2;

import java.util.Scanner;

public class Phan1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Nhap so phan tu n = ");
        int n = input.nextInt();
        int[] arr = new int[n];
        System.out.println("Nhap mang:");
        for (int i = 0; i < n; i++) {
            System.out.println("Phan tu thu"+i);
            arr[i] = input.nextInt();
        }
        System.out.print("Nhap index can xoa: ");
        int index = input.nextInt();

        for (int i = index; i < n -1; i++) {
            arr[i] = arr[i+1];
        }

        System.out.print("Mang sau khi xoa: ");
        for (int i = 0; i < n-1; i++) {
            System.out.print(arr[i] + " ");
        }


    }

}

