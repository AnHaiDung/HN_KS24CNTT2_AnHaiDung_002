package Cau1;

import java.util.Scanner;

public class Phan2 {
        public static void main(String[] args) {
                Scanner input = new Scanner(System.in);
                System.out.print("Nhap chuoi: ");
                String s = input.nextLine();
                char Char = 0;
                int check = 0;
                if (s.isEmpty()){
                        System.out.println("Loi khong nhap noi dung");
                }
                for (int i = 0; i < s.length(); i++) {
                        char c = s.charAt(i);
                        int count = 0;
                        for (int j = 0; j < s.length(); j++) {
                                if (s.charAt(j) == c) {
                                        count++;
                                }
                        }
                        if (count == 1) {
                                Char = c;
                                System.out.println(Char);
                                check =1;
                                break;
                        }
                        if (check == 0){
                                System.out.println("khong tim thay");
                                break;
                        }
                }


        }
}
