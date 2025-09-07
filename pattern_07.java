package com.codednan.Patterns;
public class  pattern_07 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print((char)(102-j)+" "); // use print instead of println
            }
            System.out.println(); // move to next line after row ends
        }
    }
}
//10 9 8 7 6 5 4 3 2 1 (10-j)+" "
//(i+" ")
//((6-i)+" ")
//((char)(97+j)+" ")
//((char)(102-j)+" ")
//((char)(97+i)+" ")
//((char)(102-i)+" ")