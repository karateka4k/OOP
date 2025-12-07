import java.util.Arrays;

public class PolyLine {
    Point[] points;
    Line[] lines;

    public PolyLine() {
    }

    public PolyLine(Point[] points) {
        this.points = points;

        //после определения точек, определяем линии
        lines = new Line[points.length - 1];
        for (int i = 0; i < points.length - 1; i++) {
            lines[i] = new Line(points[i], points[i + 1]);
        }
    }

    public String toString() {
        return "Линия " + Arrays.toString(points);
    }

    public Line[] getLines() {
        return lines;
    }

    public double getLength() {
        double length = 0;
        for (Line line : lines) {
            length += line.getLength();
        }
        return Math.round(length * 1000) / 1000d;
    }
}
