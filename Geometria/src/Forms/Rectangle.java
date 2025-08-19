package Forms;

public class Rectangle {
	private int height;
	private int width;
	 
	 
	 public Rectangle(int width, int height) {
		 this.height = height;
		 this.width = width;
		 
	 }
	 
	 public int calculateArea() {
		 return height * width;
	 }
	 
	 public void print() {
		 for(int i=0; i < height; i++) {
			 for(int j=0; j< width; j++ ) {
				 System.out.print("* ");
			 }
			 System.out.println();
		 }
	 }
	}


