package factoryPattern;

public class FactoryMethodDemo {
	public static void main(String[] args) {
		ShapeFactory factory = new ShapeFactory();
		Shape s1 = factory.create("circle");
		Shape s2 = factory.create("rectangle");
		Shape s3 = factory.create("square");
		s1.draw();
		s2.draw();
		s3.draw();
	}
}
