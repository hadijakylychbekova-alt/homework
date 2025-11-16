package org.example;

import java.util.Scanner;

public class b {
    static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String text =  sc.nextLine();
        changeString(text);

    }

    public static void changeString(String str) {
        int num = 0;
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            if(str.charAt(i) == 'a'){
                result += 'b';
                num++;
            } else if(str.charAt(i) == 'A'){
                result += 'B';
                num++;
            } else {
                result += str.charAt(i);
            }
        }
        System.out.println(result);
        System.out.println(num);
    }
}
