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

        System.out.println("\n#8.5 Дробь это число.");
        System.out.println(f1.toString() + " это:");
        System.out.println("int - " + f1.intValue());
        System.out.println("long - " + f1.longValue());
        System.out.println("float - " + f1.floatValue());
        System.out.println("double - " + f1.doubleValue());
    }
}

