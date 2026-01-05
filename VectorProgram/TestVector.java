package VectorProgram;

public class TestVector {
    public static void main(String[]args) {

        Vector2D v1 = new Vector2D(3, 6);
        Vector2D v2 = new Vector2D(5, 10);

        Vector2D added = AddVector.add(v1, v2);
        System.out.println("v1+v2 = " + added);

        Vector2D subtracted = SubtractVector.sub(v1,v2);
        System.out.println("v1-v2 = " + subtracted);

        double dot = DotProduct.dot(v1,v2);
        System.out.println("v1*v2 = " + dot);

        double Mag_v1 = Magnitude.magnitude(v1);
        double Mag_v2 = Magnitude.magnitude(v2);
        System.out.println("|v1| = " + Mag_v1);
        System.out.println("|v2| = " + Mag_v2);

        Vector2D scale = v1.scale(4);
        System.out.println("Scaled v1 = " + scale);

        Vector2D unit_v1 = v1.normalize();
        System.out.println("Unit vector v1 = " + unit_v1);

        Vector2D unit_v2 = v2.normalize();
        System.out.println("Unit of vector v2 = " + unit_v2);
    }
}
