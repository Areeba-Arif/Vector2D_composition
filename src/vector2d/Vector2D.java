package vector2d;
import point2d.Point2D;
public class Vector2D {
   private Point2D start;
   private Point2D end;

   public Vector2D (Point2D start , Point2D end){
       this.start = start;
       this.end = end;
   }

    public Vector2D (double dx  , double dy){
        this.start = new Point2D(0 ,0);
        this.end = new Point2D(dx , dy);
    }

    public Point2D getStart() {
        return start;
    }

    public Point2D getEnd() {
        return end;
    }

    public double getDx(){
       return end.getX() - start.getX();
    }

    public double getDy(){
        return end.getY() - start.getY();
    }

    public void setStart(Point2D start) {
        this.start = start;
    }

    public void setEnd(Point2D end) {
        this.end = end;
    }

//    public void setDx(double dx){
//       this.end = new Point2D(start.getX() + dx , end.getX());
//    }
//    public void setDy(double dy){
//        this.end = new Point2D(start.getY() + dy , end.getY());
//    }

    public Vector2D add(Vector2D other){
       double newDX = this.getDx() + other.getDx();
       double newDY = this.getDy() + other.getDy();
       return new Vector2D(newDX , newDY);
    }

    public Vector2D sub(Vector2D other){
        double newDX = this.getDx() - other.getDx();
        double newDY = this.getDy() - other.getDy();
        return new Vector2D(newDX , newDY);
    }

    public Vector2D mul(double scalar){
        double newDX = this.getDx() * scalar;
        double newDY = this.getDy() * scalar;
        return new Vector2D(newDX , newDY);
    }

    public double dotProduct(Vector2D other){
        return this.getDx() * other.getDx() + this.getDy() * other.getDy() ;
    }

    public double crossProduct(Vector2D other){
       return this.getDx() * other.getDx() - this.getDy() * other.getDy() ;
    }

    public double magnitude(){
       double dx = getDx();
       double dy = getDy();
       return Math.sqrt(dx*dx + dy*dy);
   }
   public Vector2D normalize(){
       double mag = magnitude();
       if(mag==0){
           return  new Vector2D(0 , 0);
       }else{
           return new Vector2D(this.getDx()/mag , this.getDy()/mag);
       }
   }

    @Override
    public String toString() {
        return "(" + String.format("%.2f" , getDx() )+ " , " + String.format("%.2f" , getDy() ) + ")";
    }
}
