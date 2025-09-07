package com.codednan.Patterns;
public class  pattern_RightAngle_02{
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(10-j+" "); // use print instead of println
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
