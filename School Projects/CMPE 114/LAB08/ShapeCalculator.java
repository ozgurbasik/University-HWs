package LAB08;
public class ShapeCalculator {

	public double calculateArea(Rectangle r) {
		return r.calculateArea();
	}

	public double calculateArea(Circle c) {
		return c.calculateArea();
	}
	public double calculateVolume(Circle c) {
		return c.calculateVolume();
	}
	public double calculateVolume(Rectangle r) {
		return r.calculateVolume();
	}
	
	public double calculateVolume(Rectangle r,boolean b) {
		if(b)
		return r.calculateVolume();
		else
		return r.getWidth()*r.getWidth()*r.getWidth();
	}
}
