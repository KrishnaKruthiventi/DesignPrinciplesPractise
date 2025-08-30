package architecturePattern;

public class MVCDemo {
	public static void main(String[] args) {
		
		Student model = new Student("S-101", "Aarti");
		StudentView view = new StudentView();
		StudentController controller = new StudentController(model, view);
		
		controller.updateView();
		controller.setStudentName("Aarti Sharma");
		controller.updateView();
	}
}
