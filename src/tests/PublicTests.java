package tests;

import planner.*;

import java.time.LocalDate;
import java.util.ArrayList;

import org.junit.Test;

public class PublicTests {

	@Test
	public void testingAssignmentCreation() {
		Assignment a = new Assignment("Chapter 1 Homework", LocalDate.of(2027, 1, 1));
		System.out.println(a.getTitle());
		System.out.println(a.getDueDate());
		System.out.println(a.isCompleted());
	}

	@Test
	public void testingAssignmentSetters() {
		Assignment a = new Assignment("Chapter 1 Homework", LocalDate.of(2027, 1, 1));
		a.setTitle("Chapter 2 Homework");
		a.setDueDate(LocalDate.of(2027, 1, 5));
		a.markComplete();
		System.out.println(a.getTitle());
		System.out.println(a.getDueDate());
		System.out.println(a.isCompleted());
	}

	@Test
	public void testingHomeworkMethods() {
		Homework hw = new Homework("Programming Homework", LocalDate.of(2027, 1, 10), "Java");
		System.out.println(hw.getTopic());
		hw.setTopic("Object Oriented Programming");
		System.out.println(hw.getTopic());
		System.out.println(hw.getTitle());
	}

	@Test
	public void testingAssessmentMethods() {
		Assessment quiz = new Assessment("Chapter 3 Quiz", LocalDate.of(2027, 1, 15), "Chapter 3", "Quiz");
		System.out.println(quiz.getChapter());
		System.out.println(quiz.getType());
		quiz.setChapter("Chapter 4");
		quiz.setType("Exam");
		System.out.println(quiz.getChapter());
		System.out.println(quiz.getType());
	}

	@Test
	public void testingCourseMethods() {
		Course course = new Course("Computer Science", "CMSC131", "Professor Smith");
		System.out.println(course.getCourseName());
		System.out.println(course.getCourseCode());
		System.out.println(course.getProfessor());
	}

	@Test
	public void testingCourseAssignments() {
		Course course = new Course("Computer Science", "CMSC131", "Professor Smith");
		Homework hw = new Homework("Programming Homework", LocalDate.of(2027, 1, 10), "Java");
		Assessment quiz = new Assessment("Chapter 3 Quiz", LocalDate.of(2027, 1, 15), "Chapter 3", "Quiz");
		course.addAssignment(hw);
		course.addAssignment(quiz);
		System.out.println(course.getAssignments().size());
		System.out.println(course.getAssignments().get(0).getTitle());
		System.out.println(course.getAssignments().get(1).getTitle());
	}

	@Test
	public void testingFindCourse() {
		Planner planner = new Planner();
		Course foundCourse = planner.findCourse("CMSC131");
		System.out.println(foundCourse);
	}

	@Test
	public void testingCountIncompleteAssignemtns() {
		Planner planner = new Planner();
		ArrayList<Assignment> assignments = new ArrayList<Assignment>();
		Assignment a1 = new Assignment("Homework 1", LocalDate.of(2027, 1, 20));
		Assignment a2 = new Assignment("Homework 2", LocalDate.of(2027, 1, 21));
		Assignment a3 = new Assignment("Homework 3", LocalDate.of(2027, 1, 22));
		a1.markComplete();
		assignments.add(a1);
		assignments.add(a2);
		assignments.add(a3);
		System.out.println(planner.countIncomplete(assignments, 0));
	}

	@Test
	public void testingDaysUntilDue() {
		Assignment upcoming = new Assignment("Upcoming Homework", LocalDate.now().plusDays(5));
		System.out.println(upcoming.getDaysUntilDue());
	}

	@Test
	public void testingSavePlanner() {
		ArrayList<Course> courses = new ArrayList<Course>();
		Course course = new Course("Computer Science", "CMSC131", "Professor Smith");
		Homework hw = new Homework("Programming Homework", LocalDate.of(2027, 1, 10), "Java");
		Assessment quiz = new Assessment("Chapter 3 Quiz", LocalDate.of(2027, 1, 15), "Chapter 3", "Quiz");
		course.addAssignment(hw);
		course.addAssignment(quiz);
		courses.add(course);
		FileManager manager = new FileManager("public_test.txt");
		manager.savePlanner(courses);
	}
}
