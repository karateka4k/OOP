package ru.courses.main;

import java.awt.*;

public class Main {
    public static void main(String[] args) {
        Point awtPoint = new Point(1,3);
        System.out.println("" + awtPoint);

        ru.courses.geometry.Point point = new ru.courses.geometry.Point(1,3);
        System.out.println("ru.courses.geometry.Point " + point);
    }
}