public class Main {
    public static void main(String[] args) {
        Point[] points = {new Point(1, 5), new Point(2, 8), new Point(5, 3), new Point(8, 9)};
        PolyLine polyline = new PolyLine(points);
        System.out.println("Ломанная " + polyline.toString());
        System.out.println("Длина Ломанной = " + polyline.length());

        Point[] closedPoints = {new Point(1, 5), new Point(2, 8), new Point(5, 3), new Point(8, 9), new Point(1, 5)};
        ClosedPolyLine closedpolyline = new ClosedPolyLine(closedPoints);
        System.out.println("Длина замкнутой ломанной = " + closedpolyline.length());


        /*
        double lengthSum = 0;
        for (Line line : polyline.getLines()) {
            lengthSum += line.getLength();
        }
        lengthSum = Math.round(lengthSum * 1000) / 1000d;
        System.out.println("Длина массива Линий = " + lengthSum);

        System.out.println("Длина Ломанной равна длине массива Линий - " + (polyline.getLength() == lengthSum));

        polyline.points[1].x = 12;
        System.out.println("Ломанная после изменений " + polyline.toString());
        System.out.println("Массив Линий после изменений " + Arrays.toString(polyline.getLines()));*/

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
        System.out.println("sum3 = " + sum3);

    }

    static double sumAll(double ...numbers){
        double sum = 0;
        for (double num : numbers){
            sum += num;
        }
        return sum;
    }
}

