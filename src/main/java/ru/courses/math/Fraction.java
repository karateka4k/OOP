package ru.courses.math;

public class Fraction extends Number {
    private int numerator;
    private int denominator;

    public Fraction (int numerator, int denominator){
        if (denominator <= 0) {
            throw new IllegalArgumentException("Для знаменателя отрицательное значение недопустимо");
        }
        this.denominator = denominator;
        this.numerator = numerator;
    }

    public String toString() {
        return numerator + " / " + denominator;
    }

    public Fraction sum(Fraction res){
        Fraction resFirst = new Fraction(numerator * res.denominator, denominator * res.denominator);
        Fraction resSecond = new Fraction(res.numerator * denominator, res.denominator * denominator);

        return new Fraction(resFirst.numerator + resSecond.numerator, resFirst.denominator);
    }

    public Fraction minus(Fraction res){
        Fraction resFirst = new Fraction(numerator * res.denominator, denominator * res.denominator);
        Fraction resSecond = new Fraction(res.numerator * denominator, res.denominator * denominator);

        return new Fraction(resFirst.numerator - resSecond.numerator, resFirst.denominator);
    }

    public Fraction minus(int x){
        return new Fraction(numerator - (x * denominator), denominator);
    }

    @Override
    public int intValue() {
        return numerator / denominator;
    }

    @Override
    public long longValue() {
        return numerator / denominator;
    }

    @Override
    public float floatValue() {
        return (float) numerator / denominator;
    }

    @Override
    public double doubleValue() {
        return (double) numerator / denominator;
    }
}
