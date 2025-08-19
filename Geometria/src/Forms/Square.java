package Forms;

public class Square {
	private double side;
	
	public Square(double side) {
	    this.side = side;
	}
	
	public double calculateArea() {
	    return side * side;
	}
	
	public void print() {
	    for (int i = 0; i < side; i++) {
	        for (int j = 0; j < side; j++) {
	            System.out.print("* ");
	        }
	        System.out.println();
	    }
	}

}
