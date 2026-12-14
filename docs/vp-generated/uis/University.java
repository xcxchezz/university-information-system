package uis;

public class University {
	final java.util.ArrayList<Faculty> faculties = new java.util.ArrayList<>();
	final java.util.ArrayList<Employee> employees = new java.util.ArrayList<>();
	final java.util.ArrayList<Project> projects = new java.util.ArrayList<>();
	final java.util.ArrayList<Course> courses = new java.util.ArrayList<>();

	private ResearchAssociate researcher(int id) {
		throw new UnsupportedOperationException();
	}

	public void registerParticipation(int employeeId, String projectName, int hours) {
		throw new UnsupportedOperationException();
	}

	public void assignCourse(int employeeId, int courseId) {
		throw new UnsupportedOperationException();
	}

	public void attach(int employeeId, String institute) {
		throw new UnsupportedOperationException();
	}

	public void show() {
		throw new UnsupportedOperationException();
	}

	public static University demo() {
		throw new UnsupportedOperationException();
	}
}