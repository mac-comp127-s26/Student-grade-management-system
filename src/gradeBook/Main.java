package gradeBook;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        GradeManager manager = new GradeManager();

        boolean active = true;

        while(active){
            System.out.println();
            System.out.println("-----Student Grade Management System-----");
            System.out.println("1: Add student");
            System.out.println("2: Show all student");
            System.out.println("3: Find student by ID ");
            System.out.println("4: Update student score");
            System.out.println("5: Delete student");
            System.out.println("6: Show average score");
            System.out.println("7: Exit");
            System.out.println("8: Choose an option: ");

            int choice = scanner.nextInt();

            if(choice == 1){
                System.out.print("Enter student ID: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Enter student name: ");
                String name = scanner.nextLine();

                System.out.print("Enter student score: ");
                double score = scanner.nextDouble();

                manager.addStudent(id, name, score);
            }else if(choice ==2){
                manager.showAllstudent();
            }else if(choice ==3){
                System.out.println("Enter student ID: ");
                int id = scanner.nextInt();
                Student student = manager.findStudentById(id);

                if(student == null){
                    System.out.println("Student not found.");
                }else {
                    student.printInfo();
                }
            }else if (choice == 4){
                System.out.println("Enter student ID: ");
                int id = scanner.nextInt();
                System.out.println("Enter new score: ");
                double newScore = scanner.nextDouble();
                manager.updateScore(id, newScore);
            }else if(choice ==5){
                System.out.println("Enter student ID: ");
                int id = scanner.nextInt();

                manager.deleteStudent(id);

            }else if(choice ==7){
                active = false;
                System.out.println("Thanks");
            }else{
                System.out.println("Invalid option.")

            }
            







        }
        scanner.close();

  
    }
}
