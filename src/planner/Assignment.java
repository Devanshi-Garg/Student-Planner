package planner;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Assignment implements Completable{
	private String title;
	private LocalDate dueDate; //Used ChatGPT to help with this
	private boolean isCompleted;
	
	public Assignment (String title, LocalDate dueDate) {
		this.title = title;
		this.dueDate = dueDate;
	}
	
	public String getTitle() {
		return this.title;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	public LocalDate getDueDate() {
		return this.dueDate;
	}
	
	public void setDueDate(LocalDate dueDate){
		this.dueDate = dueDate;
	}
	
	public boolean isCompleted() {
		return this.isCompleted;
	}

	public void markComplete() {
		isCompleted = true;
	}
	
	//Used ChatGPT to help with this
	public boolean isOverdue() {
		LocalDate currentDate = LocalDate.now();
		if (this.dueDate.isBefore(currentDate) && !isCompleted) {
			return true;
		}
		return false;
	}
	
	//Used ChatGPT to help with this
	public long getDaysUntilDue() {
    return ChronoUnit.DAYS.between(LocalDate.now(), dueDate);
  }
	
	public String toString() {
		return this.title + " is due on: " + this.dueDate + 
				" and is Complete: " + this.isCompleted;
	}

}
