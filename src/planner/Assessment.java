package planner;
import java.time.LocalDate;

public class Assessment extends Assignment {
	private String chapter;
	private String type;
	
	public Assessment(String title, LocalDate dueDate, String chapter, String type) {
		super(title,dueDate);
		this.chapter = chapter;
		this.type = type;
	}
	
	public String getChapter() {
		return this.chapter;
	}
	
	public void setChapter(String chapter) {
	    this.chapter = chapter;
	}
	
	public String getType() {
		return this.type;
	}
	
	public void setType(String type) {
	    this.type = type;
	}
	
	public String toString() {
		return super.toString() + " Type: " + this.type 
				+ " Chapter: " + this.chapter; 
	}

}
