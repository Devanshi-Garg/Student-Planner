package planner;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Planner {
	private ArrayList<Course> courses;
	private FileManager fileManager; 	//Used ChatGPT to help with this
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

	//Used ChatGPT to help with this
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
			a = new Homework(title, localDate, topic);
		} else if (choice == 2) {
			System.out.println("Enter Quix Chapter: ");
			String chapter = input.nextLine();
			a = new Assessment(title, localDate, chapter, "Quiz");
		} else if (choice == 3) {
			System.out.println("Enter Exam Chapters: ");
			String chapter = input.nextLine();
			a = new Assessment(title, localDate, chapter, "Exam");
		} else {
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

	public int countAllIncomplete() {
		int total = 0;
		for (Course c : courses) {
			total += countIncomplete(c.getAssignments(), 0);
		}
		return total;
	}

	public void savePlanner() {
		fileManager.savePlanner(courses);
	}

	public void displayMenu() {
		System.out.println("\n===== STUDENT PLANNER ===== \n" 
		+ "1. Add a Course \n"
		+ "2. Display All Courses \n" 
		+ "3. Add an Assignment \n"
		+ "4. Display All Assignments \n" 
		+ "5. Display Assignments for a Specific Course \n"
		+ "6. Mark an Assignment as Complete \n" 
		+ "7. Count Incomplete Assignments \n" 
		+ "8. Save Planner \n"
		+ "9. Exit \n" 
		+ "Enter your choice: ");
	}

	//Used ChatGPT to help with this
	public void run() {
		int choice = 0;
		while (choice != 9) {
			displayMenu();
			if (!input.hasNextInt()) {
			    System.out.println("Please enter a number.");
			    input.nextLine();
			    continue;
			}
			choice = input.nextInt();
			input.nextLine();
			if (choice == 1) {
				addCourse();
			} else if (choice == 2) {
				displayCourses();
			} else if (choice == 3) {
				addAssignment();
			} else if (choice == 4) {
				displayAllAssignments();
			} else if (choice == 5) {
				System.out.println("Enter course code:");
				String code = input.nextLine();
				displayCourseAssignments(code);
			} else if (choice == 6) {
				System.out.println("Enter assignment title:");
				String title = input.nextLine();
				markAssignmentComplete(title);
			} else if (choice == 7) {
				System.out.println("Incomplete assignments: " + countAllIncomplete());
			} else if (choice == 8) {
				savePlanner();
			} else if (choice == 9) {
				savePlanner();
				System.out.println("Goodbye!");
			} else {
				System.out.println("Invalid choice. Please try again.");
			}
		}
	}
}