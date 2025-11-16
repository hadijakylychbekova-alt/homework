package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();
        changeString(text);



    }
    public static void changeString(String str) {
        int num = 0;
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            if(str.charAt(i) == 'a'){
                result += 'b';
                num++;
            } else {
                result += str.charAt(i);
            }
        }
        System.out.println(result);
        System.out.println(num);
    }
}


