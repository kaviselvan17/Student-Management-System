import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        studentservice Studentservice = new studentservice();
        Scanner scan = new Scanner(System.in);
        int choice;
        do{
         System.out.println("\nstudent Management System");
        
          System.out.println("1. AddMultipleStudents");
          System.out.println("2. DisplayStudentsList");
          System.out.println("3. AddCourses");
          System.out.println("4. RemoveStudents"); 
          System.out.println("5. MatchStudentCourse");
          System.out.println("6. Exit");  
          System.out.print("Enter choice: ");
            choice = scan.nextInt();
                switch (choice) {
                    case 1 ->Studentservice.addMultiplestudent();
                    case 2 ->Studentservice.displaystudentslist();
                    case 3 ->Studentservice.AddCourses();
                    case 4 ->Studentservice.removestudents();
                    case 5 ->Studentservice.matchStudentCourse();
                    case 6-> System.out.println("Exiting...");
                    default -> System.out.println("Invalid choice!");
                }
                
                 
            } while (choice != 6);
    }
}
