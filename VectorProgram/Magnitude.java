package VectorProgram;

public class Magnitude {
    public static double magnitude(Vector2D v){
        return Math.sqrt((v.getX() * v.getX()) + v.getY() * v.getY());
    }
}
