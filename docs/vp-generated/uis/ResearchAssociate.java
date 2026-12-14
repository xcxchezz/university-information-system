package uis;

public class ResearchAssociate extends Employee {
	final String fieldOfStudy;
	final java.util.ArrayList<Institute> institutes = new java.util.ArrayList<>();

	public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy, Institute institute) {
		throw new UnsupportedOperationException();
	}

	public void join(Institute institute) {
		throw new UnsupportedOperationException();
	}
}