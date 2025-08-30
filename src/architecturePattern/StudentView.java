package architecturePattern;

public class StudentView {
	
	public void render(Student s) {
		System.out.println("Student View");
		System.out.println("-------------");
		System.out.println("ID:   "+ s.getId());
		System.out.println("Name: " + s.getName());
		System.out.println();
	}
}
