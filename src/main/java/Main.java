public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        Line line1 = new Line(new Point(3,5), new Point(4,8));
        Line line2 = new Line(new Point(1,5), new Point(4,8));
        Line line3 = new Line(new Point(3,5), new Point(4,8));

        System.out.println(line1.equals(line2));
        System.out.println(line1.equals(line3));
        System.out.println(line2.equals(line3));

        System.out.println("--------------");
        Line lineClone = line1.clone();
        System.out.println(line1.equals(lineClone));


    }
        /*Line line1 = new Line(1,3,5,8);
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
    }*/
}

