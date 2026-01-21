public class Main {
    public static void main(String[] args) {
        Point[] points = {new Point(1, 5), new Point(2, 8), new Point(5, 3), new Point(8, 9)};

        PolyLine polyline = new PolyLine(points);
        System.out.println("Ломанная " + polyline.toString());
        System.out.println("Длина Ломанной = " + polyline.getLength());

        ClosedPolyLine closedpolyline = new ClosedPolyLine(points);
        System.out.println("Длина замкнутой ломанной = " + closedpolyline.getLength());

        System.out.println("\n # 8.3 Measurable");
        lengthLine(polyline,closedpolyline);

        }

    static void lengthLine(Measurable ...length){
        for (Measurable len: length){
            System.out.println(len);
            System.out.println("Длина = " + len.getLength());
        }

    }
}

interface Measurable{
    double getLength();
}
