package LAB08;
public class Circle extends Shape {

	private double pi = Math.PI;
	private double radius;

	public double getRadius() {
		return radius;
	}

	public void setRadius(double radius) {
		this.radius = radius;
	}

	public Circle(double radius) {
		this.radius = radius;
	}

	public double calculateArea() {
		double t = pi * radius * radius;
		return t;
	}
	public double calculateVolume() {
		return radius*radius*radius;
	}
	
}
