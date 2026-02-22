import java.util.ArrayList;
import java.util.Scanner;
import java.lang.System;
public class studentservice {
    private ArrayList<student>students;
    private ArrayList<course>courses;
    private Scanner scan=new Scanner (System .in);

public studentservice(){
    students=new ArrayList<>();
    courses=new ArrayList<>();
}
// add a book
    public  void addstudent(){
      
        System.out.print("enter id:");
        int id=scan.nextInt();
        scan.nextLine();
        System.out.print("enter name:");
        String name=scan.nextLine();
        System.out.print("enter age:");
        int age=scan.nextInt();
        students.add(new student(id,name,age));
         System.out.println("student added successfully!");}
    
    public  void addMultiplestudent() {
    System.out.print("How many students you want to add: ");
    int n = scan.nextInt();
    scan.nextLine();

    for (int i = 0; i < n; i++) {
        System.out.println("\nEnter details for student " + (i + 1));
        addstudent();
}}

    public void displaystudentslist(){
        System.out.println("list of students");
        for (student students:students){
            System.out.println(students);
        } 
    }
    public void removestudents(){
        System.out.println("enter student id");
        int id=scan.nextInt();
        scan.nextLine();
        boolean found=false;
        for(int i=0;i<students.size();i++){
            if(students.get(i).id==id){
                students.remove(i);
                found=true;
                System.out.println("student removed successfully");
                break;}}}
   
    public void courses(){
       
        System.out.print("enter courseid:");
        int courseid=scan.nextInt();
        scan.nextLine();
        System.out.print("enter couresename:");
        String coursename=scan.nextLine();
        System.out.println("semester:");
        String semester=scan.nextLine();
        courses.add(new course(courseid,coursename,semester));
         System.out.println("your added successfully!");}
     
    public  void AddCourses() {
    System.out.print("How many student courses you want to add: ");
    int n = scan.nextInt();
    scan.nextLine();

    for (int i = 0; i < n; i++) {
        System.out.println("\nEnter details for student " + (i + 1));
        courses();}}
    
public void matchStudentCourse() {
    for (student s : students) {
        for (course c : courses) {

            if (s.id == c.courseid) {
                System.out.println("Match Found!");
                System.out.println("Student: " + s.name + " Id:"+s.id + " Course: " + c.coursename +" Semester:"+c.semester);
            }

        }
    }
}         
    }

        
    