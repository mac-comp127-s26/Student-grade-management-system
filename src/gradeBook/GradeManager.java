package gradeBook;
import java.util.*;
public class GradeManager {
    private ArrayList<Student> students;

    public GradeManager(){
        students = new ArrayList<>();
    }


    public void addStudent(int id, String name, double score){
        Student student = new Student(id, name, score);
        students.add(student);
        System.out.println("Student added successfully.");
    }

    public void showAllstudent(){
        if(students.isEmpty()){
            System.out.println("NO students found.");
            return;
        }
        for(Student student : students){
            student.printInfo();
        }
    }

    public Student findStudentById(int id){
        for(Student student : students){
            if(student.getId()==id){
                return student;
            }
        }
        return null;
    }

    public void updateScore(int id, double newScore){
        Student student = findStudentById(id);

        if(student == null){
            System.out.println("Student not found.");
        }else{
            students.remove(student);
            System.out.println("Student deleted successfully");

        }
    }
    public void deleteStudent(int id){
        Student student = findStudentById(id);
        if(student == null){
            System.out.println("Student not found");
        }else{
            students.remove(student);
            System.out.println("Student deleted successfully");
        }
    }



    public void showAverageScore(){
        if(students.isEmpty()){
            System.out.println("No students found.");
            return;
        }

        double total =0;

        for(Student student : students){
            total += student.getScore();
        }
        double average = total / students.size();
        System.out.println("Average score: " + average);




    }


}
