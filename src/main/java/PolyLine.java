import java.util.Arrays;
import java.util.Objects;

class PolyLine{
    Point[] points;

    public PolyLine(Point... points) {
        this.points = points;
    }

    public double length(){
        double sum=0,len1,len2;
        for(int i=0;i<points.length-1;i++){
            len1=points[i].x-points[i-1].x;
            len2=points[i].y-points[i-1].y;
            sum+=Math.sqrt(len1*len1+len2*len2);
        }
        return sum;

    }

    @Override
    public boolean equals(Object pl){
        if(this == pl) return true;
        if(pl == null || getClass() != pl.getClass()) return false;
        PolyLine polyLine = (PolyLine) pl;
        return Objects.equals(points, polyLine.points);
    }

}
