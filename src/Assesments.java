import java.time.LocalDate;

public class Assesments extends Assignment {
	private String subject;
	private String type;
	
	public Assesments(String title, LocalDate dueDate, String subject, String type) {
		super(title,dueDate);
		this.subject = subject;
		this.type = type;
	}
	
	public String getSubject() {
		return this.subject;
	}
	
	public void setSubject(String subject) {
	    this.subject = subject;
	}
	
	public String getType() {
		return this.type;
	}
	
	public void setType(String type) {
	    this.type = type;
	}
	
	public String toString() {
		return super.toString() + " Type: " + this.type 
				+ " Subject: " + this.subject; 
	}

}
