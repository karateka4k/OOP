import java.util.Objects;

public class Line {
    Point start,end;

    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }



    @Override
    public boolean equals(Object l){
        if(this == l) return true;
        if(l == null || !(l instanceof Line)) return false;
        Line line = (Line) l;
        return Objects.equals(start.x, line.start.x) && Objects.equals(start.y, line.start.y)
                && Objects.deepEquals(end.x, line.end.x) && Objects.deepEquals(end.y, line.end.y);
    }

    @Override
    public int hashCode(){
        return Objects.hash(start,end);
    }

    @Override
    public Line clone(){
        Line l = new Line(start,end);
        return l;
    }
}
