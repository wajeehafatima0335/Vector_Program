package VectorProgram;

public class SubtractVector {
    public static Vector2D sub(Vector2D v1, Vector2D v2){
        double newX = v1.getX() - v2.getX();
        double newY = v1.getY() - v2.getY();
        
        return  new Vector2D (newX, newY);
    }
}
