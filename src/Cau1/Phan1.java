package Cau1;

import java.util.Scanner;

public class Phan1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Nhap chuoi: ");
        String s = input.nextLine().trim();
        String cleaned = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isLetter(c) || Character.isWhitespace(c)) {
                cleaned += c;
            } else {
                cleaned += " ";
            }
        }
        String[] words = cleaned.split("\\s+");
        String result = "";
        for (String word : words) {
            if (!word.isEmpty()) {
                String firstChar = word.substring(0, 1).toUpperCase();
                String rest = word.substring(1).toLowerCase();
                result += firstChar + rest + " ";
            }
        }
        System.out.println("Ket qua: " + result.trim());
    }
}
