import java.util.Arrays;

public class PolyLine {
    Point[] points;

    public PolyLine(Point... points) {
        this.points = points;
    }

    public String toString() {
        return "Линия " + Arrays.toString(points);
    }

    public double length() {
        double sum = 0, len1, len2;
        for (int i = 0; i < points.length - 1; i++) {
            len1 = points[i].x - points[i+1].x;
            len2 = points[i].y - points[i+1].y;
            sum += Math.sqrt(len1 * len1 + len2 * len2);
        }
        return sum;
    }
}

class ClosedPolyLine extends PolyLine {
    public ClosedPolyLine(Point... points) {
        super(points);
        points = addFirstPoint(points);
    }

    private Point[] addFirstPoint(Point[] points) {
        Point[] newPoints = new Point[points.length+1];
        System.arraycopy(points, 0, newPoints, 1, points.length);
        newPoints = new Point[]{points[points.length - 1]};
        return newPoints;
    }

    @Override
    public double length() {
        double length = super.length();
        return length + distance(points[points.length-1], points[0]);
    }

    private double distance(Point last, Point first) {
        return Math.sqrt(Math.pow(last.x - first.x, 2) + Math.pow(last.y - first.y, 2));
    }
}
