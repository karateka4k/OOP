package ru.courses.main;

import static java.lang.Math.pow;
import static java.lang.Integer.parseInt;


public class Main {
    public static void main(String[] args) {
        System.out.println("pow(4,2) = " + powXY("4","2"));
    }

    public static double powXY(String x,String y){
        return pow(parseInt(x),parseInt(y));
    }
}