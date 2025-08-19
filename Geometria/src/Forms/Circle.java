package Forms;
 
public class Circle {
    private double Radius;

    public static final double PI = 3.141592653589793;

public Circle(double Radius){
    this.Radius = Radius;
}

public double calculateArea() {
	    return PI * (Radius * Radius);
	}
    
}
