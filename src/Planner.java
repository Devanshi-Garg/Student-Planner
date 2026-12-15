import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Planner {
	private ArrayList<Course> courses;
	private FileManager fileManager;
	private Scanner input;

	public Planner() {
		courses = new ArrayList<Course>();
		fileManager = new FileManager("planner.txt");
		input = new Scanner(System.in);
	}

	public void addCourse() {
		System.out.println("Enter course name: ");
		String courseName = input.nextLine();
		System.out.println("Enter course code: ");
		String courseCode = input.nextLine();
		System.out.println("Enter professor name: ");
		String professor = input.nextLine();
		Course course = new Course(courseName, courseCode, professor);
		courses.add(course);
	}

	public void displayCourses() {
		for (Course c : courses) {
			System.out.println(c);
		}
	}

	public Course findCourse(String courseCode) {
		for (Course c : courses) {
			if (c.getCourseCode().equals(courseCode)) {
				return c;
			}
		}
		return null;
	}

	public void displayCourseAssignments(String courseCode) {
		Course c = findCourse(courseCode);
		if (c != null) {
			c.displayAssignments();
		} else {
			System.out.println("Course not found.");
		}
	}

	public void displayAllAssignments() {
		for (Course c : courses) {
			System.out.println(c.getCourseName());
			c.displayAssignments();
		}
	}
	
	public void markAssignmentComplete(String title) {
	    for (Course c : courses) {
	        for (Assignment a : c.getAssignments()) {
	            if (a.getTitle().equals(title)) {
	                a.markComplete();
	                System.out.println("Assignment completed!");
	                return;
	            }
	        }
	    }

	    System.out.println("Assignment not found.");
	}
	
	public void addAssignment() {
		System.out.println("Enter the course code:");
	    String code = input.nextLine();

	    Course selectedCourse = findCourse(code);

	    if (selectedCourse == null) {
	        System.out.println("Course not found.");
	        return;
	    }
		
		System.out.println("What type of assignment would you like to add?\n"
				+ "1. Homework\n 2. Quiz \n 3. Exam");
		int choice = input.nextInt();
		input.nextLine();
		System.out.print("Enter Assignment title: ");
		String title = input.nextLine();
		System.out.print("Enter a date (YYYY-MM-DD): ");
        String date = input.nextLine(); 
        LocalDate localDate = LocalDate.parse(date);
        
		Assignment a;
		if (choice == 1) {
			System.out.println("Enter Homework Topic: ");
			String topic = input.nextLine();
			a = new Homework(title,localDate,topic);
		}
		else if (choice == 2) {
			System.out.println("Enter Quix Chapter: ");
			String chapter = input.nextLine();
			a = new Assesment(title,localDate,chapter,"Quiz");
		}
		else if (choice == 3) {
			System.out.println("Enter Exam Chapters: ");
			String chapter = input.nextLine();
			a = new Assesment(title,localDate,chapter,"Exam");
		}
		else {
			System.out.println("Invalid choice.");
	        return;
		}
		
		selectedCourse.addAssignment(a);
		System.out.println("Assignment successfully added!");
	}
	
	public int countIncomplete(ArrayList<Assignment> assignments, int index) {
	    if (index == assignments.size()) {
	        return 0;
	    }
	    int count = 0;
	    if (!assignments.get(index).isCompleted()) {
	        count = 1;
	    }
	    return count + countIncomplete(assignments, index + 1);
	}
	
	public void savePlanner() {
	    fileManager.savePlanner(courses);
	}
}