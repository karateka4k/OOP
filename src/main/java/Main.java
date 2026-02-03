import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Point[] points = {new Point(1, 5), new Point(2, 8), new Point(5, 3), new Point(8, 9)};
        Point[] points2 = {new Point(3, 5), new Point(2, 3), new Point(5, 3), new Point(3, 9)};

        PolyLine polyline1 = new PolyLine(points);
        PolyLine polyline2 = new PolyLine(points2);
        PolyLine polyline3 = new PolyLine(points);

        System.out.println(polyline1.equals(polyline2));
        System.out.println(polyline1.equals(polyline3));
        System.out.println(polyline2.equals(polyline3));




        /*
        PolyLine polyline = new PolyLine(points);
        System.out.println("Ломанная " + polyline.toString());
        System.out.println("Длина Ломанной = " + polyline.getLength());
        System.out.println("Массив Линий " + Arrays.toString(polyline.getLines()));

        double lengthSum = 0;
        for (Line line : polyline.getLines()) {
            lengthSum += line.getLength();
        }
        lengthSum = Math.round(lengthSum * 1000) / 1000d;
        System.out.println("Длина массива Линий = " + lengthSum);

        System.out.println("Длина Ломанной равна длине массива Линий - " + (polyline.getLength() == lengthSum));

        polyline.points[1].x = 12;
        System.out.println("Ломанная после изменений " + polyline.toString());
        System.out.println("Массив Линий после изменений " + Arrays.toString(polyline.getLines()));

    }*/
    }
}

