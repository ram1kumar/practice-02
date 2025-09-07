package com.codednan.Patterns;
public class  pattern_RightAngle {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* "); // use print instead of println
            }
            System.out.println(); // move to next line after row ends
        }
    }
}