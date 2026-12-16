package planner;
import java.util.ArrayList;

public class Course {
	private String courseName;
	private String courseCode;
	private String professor;
	private ArrayList<Assignment> assignments;

	public Course(String courseName, String courseCode, String professor) {
		this.courseName = courseName;
		this.courseCode = courseCode;
		this.professor = professor;
		assignments = new ArrayList<Assignment>();
	}

	public String getCourseName() {
		return this.courseName;
	}

	public String getCourseCode() {
		return this.courseCode;
	}

	public String getProfessor() {
		return this.professor;
	}

	public ArrayList<Assignment> getAssignments() {
		return new ArrayList<Assignment>(assignments);
	}

	public void addAssignment(Assignment a) {
		assignments.add(a);
	}

	public void displayAssignments() {
		if (assignments.size() == 0) {
			System.out.println("No assignments for this course.");
		} else {
			for (Assignment a : assignments) {
				System.out.println(a);
			}
		}
	}

	public String toString() {
		return this.courseName + " (" + this.courseCode + ") is taught by " + this.professor;
	}
}
