package org.example;

import java.util.Scanner;

public class c {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        test(text);
    }
    static void test(String str) {
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            switch (str.charAt(i)) {
                case 'A':
                    result += 'B';
                    break;
                case 'a':
                    result += 'b';
                    break;
                case 'B':
                    result += 'A';
                    break;
                case 'b':
                    result += 'a';
                    break;

            }

        }
        System.out.println(result);
    }
}
