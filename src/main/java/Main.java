public class Main {
    public static void main(String[] args) {
        Fraction f1 = new Fraction(1,3);
        System.out.println("f1 = " + f1.toString());

        Fraction f2 = new Fraction(2,5);
        System.out.println("f2 = " + f2.toString());

        Fraction f3 = new Fraction(7,8);
        System.out.println("f3 = " + f3.toString());

        Fraction res = f1.sum(f2).sum(f3).minus(5);
        System.out.println("res = " + res.toString());

    }
}

