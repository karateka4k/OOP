public class Main {
    public static void main(String[] args) throws Exception {
        Point point1 = new Point(7,5);
        Point point2 = new Point(4,5);
        Point point3 = new Point(4,5);

        System.out.println(point1.equals(point2));
        System.out.println(point1.equals(point3));
        System.out.println(point2.equals(point3));

        Point pointClone = point1.clone();
        System.out.println(point1.equals(pointClone));


        /*
        Fraction f1 = new Fraction(1,3);
        System.out.println("f1 = " + f1.toString());

        Fraction f2 = new Fraction(2,5);
        System.out.println("f2 = " + f2.toString());

        Fraction f3 = new Fraction(7,8);
        System.out.println("f3 = " + f3.toString());

        Fraction res = f1.sum(f2).sum(f3).minus(5);
        System.out.println("res = " + res.toString());

        System.out.println("\n#8.5 Дробь это число");
        System.out.println(f1.toString() + " это:");
        System.out.println("int - " + f1.intValue());
        System.out.println("long - " + f1.longValue());
        System.out.println("float - " + f1.floatValue());
        System.out.println("double - " + f1.doubleValue());

        System.out.println("\n#8.6 Сложение");
        double sum = sumAll(2, new Fraction(3,5).doubleValue(),2.3);
        System.out.println("sum1 = " + sum);
        double sum2 = sumAll(3.6, new Fraction(49,12).doubleValue(),3,new Fraction(3,2).doubleValue());
        System.out.println("sum2 = " + sum2);
        double sum3 = sumAll(new Fraction(1,3).doubleValue(),1);
        System.out.println("sum3 = " + sum3);*/

    }

    /*static double sumAll(double ...numbers){
        double sum = 0;
        for (double num : numbers){
            sum += num;
        }
        return sum;
    }*/
}

