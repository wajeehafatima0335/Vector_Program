package VectorProgram;

public class Vector2D {
    double x;
    double y;

    public Vector2D(double x, double y){
        this.x = x;
        this.y = y;
    }

    public Vector2D scale(double factor){
        return new Vector2D(this.x *factor , this.y * factor );
    }

    public Vector2D normalize(){
        double mag = Math.sqrt(x*x + y*y);
        if( mag == 0 ){
            throw new ArithmeticException("cannot normalize zero vector");
        }
        return new Vector2D(this.x/mag, this.y/mag);

    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }
    public String toString(){
        return " ( " + x + " , " + y + " ) " ;
    }
}
