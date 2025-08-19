import Forms.Square;
import Forms.Triangle;
import Forms.Circle;
import Forms.Rectangle;

public class Main {

	public static void main(String[] args) {
		Square mySquare = new Square(5);
		    System.out.println("Área do quadrado: " + mySquare.calculateArea());
		    System.out.println("\nDesenho do quadrado:");
		    mySquare.print();
		    System.out.println();
		
		Rectangle myRectangle = new Rectangle(5,3);
			System.out.println("\n Área do retângulo: "+ myRectangle.calculateArea());
			System.out.println("Desenho do retângulo");
			myRectangle.print();
		
		Circle mytCircle = new Circle(7);
			System.out.println("\n Área do circulo: "+ mytCircle.calculateArea());
		
		Triangle myTriangle = new Triangle(5,15);
			System.out.println("\n Área do triangulo: "+ myTriangle.calculateArea());

	}

}
