package planner;

import java.io.*;
import java.util.ArrayList;

public class FileManager {
	private String fileName;
	//Used ChatGPT to help with class
	
	public FileManager(String fileName) {
		this.fileName = fileName;
	}
	
	public void savePlanner(ArrayList<Course> courses) {
		try {
			PrintWriter output = new PrintWriter(new FileWriter(fileName));
			for (Course c : courses) {
				output.println("COURSE");
				output.println(c.getCourseName());
				output.println(c.getCourseCode());
				output.println(c.getProfessor());

				for (Assignment a : c.getAssignments()) {
					if (a instanceof Homework) {
						Homework h = (Homework) a;
						output.println("HOMEWORK");
						output.println(h.getTitle());
						output.println(h.getDueDate());
						output.println(h.getTopic());
						output.println(h.isCompleted());
					} else if (a instanceof Assessment) {
						Assessment test = (Assessment) a;
						output.println("ASSESSMENT");
						output.println(test.getTitle());
						output.println(test.getDueDate());
						output.println(test.getChapter());
						output.println(test.getType());
						output.println(test.isCompleted());
					}
				}
				output.println("END_COURSE");
			}
			output.close();
			File file = new File(fileName);
			System.out.println("Planner saved!");
			System.out.println("File saved at: " + file.getAbsolutePath());
			
		} catch (IOException e) {
			System.out.println("Error saving planner.");
		}
	}
}