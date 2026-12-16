Student Planner - Assignment Tracker 


1. Project Overview
The Student Planner is designed to help students organize their courses and keep track of their assignments, homework,
quizzes, and exams. The program allows users to create courses, add assignments with due dates, view their assignments,
and mark assignments as completed. The goal of this project is to motivate students to keep track of their academic
responsibilities, and provide them with a simple way to manage it.  


3. Instruction for Compiling and Running 
Requirements 
- Java Development Kit (JDK)
- Eclipse IDE 

Running the Program in Eclipe
1. Open Eclipse and import the Student Planner project.
2. Right-click Driver.java in the planner package and select Run As → Java Application**.
3. The Student Planner menu will appear in the Console.
4. Enter the number corresponding to the action you want to perform.

The program automatically saves the planner information to a text file named 
`planner.txt` when the user chooses to save or exits the program.


3. Classes and Their Roles
| Class / Interface | Role |
|---|---|
| `Driver` | Contains the main method and starts the program. |
| `Planner` | Controls the application, displays the menu, accepts user input, and manages courses and assignments. |
| `Course` | Stores course information, including the course name, course code, professor, and assignments. |
| `Assignment` | Parent class that stores general assignment information, such as the title, due date, and completion status. |
| `Homework` | Subclass of Assignment that includes an additional topic field. |
| `Assesment` | Subclass of Assignment that represents quizzes and exams and stores the chapter and assessment type. |
| `Completable` | Interface that defines methods for checking whether an assignment is completed and marking it as complete. |
| `FileManager` | Handles saving planner information to a text file. |


4. Features
The Student Planner includes the following features:

- Add Courses: Create courses by entering the course name, course code, and professor.
- Display Courses: View all courses that have been added to the planner.
- Add Assignments: Add homework, quizzes, and exams to a specific course.
- Display Assignments: View all assignments or view assignments for an individual course.
- Mark Assignments Complete: Update an assignment's completion status when it has been finished.
- Count Incomplete Assignments: Calculate the number of assignments that have not yet been completed using recursion.
- Check Due Dates: Determine whether assignments are overdue and calculate the number of days until they are due.
- Save Planner: Write course and assignment information to a text file so that the information is stored outside the program.


5. Challenges Faced and What I Learned
One of the main challenges I faced while developing this project was organizing the different classes and 
deciding how they should interact. I had to determine which information belonged in each class and how to avoid 
repeating code. I solved this issue by creating a UML before starting my program, allowing me to see which class 
and methods would work best in the interface, parent class and sub classes. 

Another challenge was implementing the recursive method to count incomplete assignments. Instead of using a loop, 
I had to break the problem into smaller steps by checking one assignment at a time and recursively moving to the 
next assignment until the end of the ArrayList was reached.

I also learned how to use file output to save information to a text file. This required figuring out how to organize
the information so that courses and their assignments could be written in a structured format.


6. Debugging Summary
Bug 1: Text File Not Appearing After Saving
One issue I encountered was having the savePlanner() method run successfully. Even though the method logic
seemed to be correct, I could not find where the text file that was supposed to be created. I initially thought
the file was not being saved correctly. To identify the problem, I used print debugging by adding a statement to
display the file's absolute path using getAbsolutePath(). This helped me determine where Java was actually creating
the file. I also referred to ChatGPT to help figure out if there was an error in my actual code.

Bug 2: Counting Incomplete Assignments**
Another challenge was making sure the recursive countIncomplete() method correctly counted assignments that had 
not been completed. I needed to account for both completed and incomplete assignments while ensuring the method 
stopped when it reached the end of the ArrayList. I reviewed the recursive method and tested it with different 
situations, including an empty list, a list where all assignments were completed, and a list containing a mixture 
of completed and incomplete assignments. 


7. Initial Proposal
For this project I am planning to create a Student Planner/Assignment tracker, that I will hopefully use more
consistently in the following semesters. The program will help me organize all my homework assignments, projects,
quizzes and important dates/deadlines in one place. It will also have classes where I can organize all the courses
and assign assignments respectively. The above gives a bit of detail about what classes I plan to have. I will try
to incorporate file input but having all information in 1 file, and having the program breakdown the file so that the
information is easier to read. Overall, I want to create a project that will motivate me to actually use an assignment
tracker (better then the one on canvas) that also allows me to see things that are due at a later in the year, ahead
of time, and allows me to be more organized and manage my time better.  
