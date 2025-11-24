public class Main {
    public static void main(String[] args) {

        Line line1 = new Line(1,3,5,8);
        Line line2 = new Line(10,11,15,19);
        Line line3 = new Line(line1.endPoint, line2.startPoint);

        System.out.println("изначальная линия 3 - " + line3);

        line3.startPoint.x = 10;
        line3.startPoint.y = 7;
        line3.endPoint.x = 12;
        line3.endPoint.y = 8;

        System.out.println("итоговая линия 3 - " + line3);

        double sum = line1.getLength() + line2.getLength() + line3.getLength();
        System.out.println("Суммарная длина трех линий = " + Math.round(sum *1000)/1000d);
    }
}

