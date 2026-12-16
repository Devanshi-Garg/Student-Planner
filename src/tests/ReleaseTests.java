package tests;

import planner.*;

import java.time.LocalDate;
import java.util.ArrayList;

import org.junit.Test;

public class ReleaseTests {

	@Test
	public void testingOverdueAssignment() {
		Assignment overdue = new Assignment("Old Homework", LocalDate.of(2020, 1, 1));
		System.out.println(overdue.isOverdue());
	}

	@Test
	public void testingCompletedOverdueAssignment() {
		Assignment overdue = new Assignment("Old Homework", LocalDate.of(2020, 1, 1));
		overdue.markComplete();
		System.out.println(overdue.isOverdue());
	}

	@Test
	public void testingDaysUntilDue() {
		Assignment upcoming = new Assignment("Upcoming Homework", LocalDate.now().plusDays(5));
		System.out.println(upcoming.getDaysUntilDue());
	}

	@Test
	public void testingEmptyAssignemntList() {
		ArrayList<Assignment> emptyList = new ArrayList<Assignment>();
		Planner planner = new Planner();
		System.out.println(planner.countIncomplete(emptyList, 0));
	}

	@Test
	public void testingAllAssignmnetsCompleted() {
		Planner planner = new Planner();
		ArrayList<Assignment> completedList = new ArrayList<Assignment>();
		Assignment a1 = new Assignment("Homework 1", LocalDate.now().plusDays(2));
		Assignment a2 = new Assignment("Homework 2", LocalDate.now().plusDays(3));
		a1.markComplete();
		a2.markComplete();
		completedList.add(a1);
		completedList.add(a2);
		System.out.println(planner.countIncomplete(completedList, 0));
	}

	@Test
	public void testingAllAssignmentsIncomplete() {
		Planner planner = new Planner();
		ArrayList<Assignment> incompleteList = new ArrayList<Assignment>();
		incompleteList.add(new Assignment("Homework 3", LocalDate.now().plusDays(4)));
		incompleteList.add(new Assignment("Homework 4", LocalDate.now().plusDays(6)));
		System.out.println(planner.countIncomplete(incompleteList, 0));
	}
}
