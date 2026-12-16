package planner;
import java.time.LocalDate;

public class Homework extends Assignment{
	private String topic;
	
	public Homework(String title, LocalDate dueDate, String topic) {
		super(title,dueDate);
		this.topic = topic;
	}
	
	public String getTopic() {
		return this.topic;
	}
	
	public void setTopic(String topic) {
		this.topic = topic;
	}
	
	public String toString() {
		return super.toString() + " Topic: " + this.topic;
	}

}
