package org.example;

import java.util.Scanner;

public class d {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        word(text);

    }
    public static void word(String str) {
        String res ="";
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ') {
                break;
            }else{
                res += str.charAt(i);
            }
        }
        System.out.println(res);


    }

}
