
public class Circle {
	private double radius=1;
	private int numberOfObjects=0;
	
	Circle c = new Circle();
	
	Circle(){
		numberOfObjects++;
	}
	
	Circle(double radius){
		this.radius = radius;
		numberOfObjects++;
	}
	
	double getRadius() {
		return radius;
	}
	
	void setRaduis(double radius) {
		
	}
	
	int getNumberOfObjects() {
		return numberOfObjects;
	}
	
	double getArea() {
		return 3.14*radius*radius;
	}
}

