package uis;

import java.time.LocalDate;

public class Project {
	final String name;
	final LocalDate start;
	final LocalDate end;
	final java.util.ArrayList<Participation> participants = new java.util.ArrayList<>();

	public Project(String name, LocalDate start, LocalDate end) {
		throw new UnsupportedOperationException();
	}

	public void add(ResearchAssociate researcher, int hours) {
		throw new UnsupportedOperationException();
	}
}