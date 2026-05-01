package gradeBook;

public class Student {
    private String name;
    private int id;
    private double score;

    public Student(int id, String name, double score){
        this.id = id;
        this.name = name;
        this.score = score;
    }

    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public double getScore(){
        return score;
    }


    public String getGrade(){
        if(score >= 90){
            return"A";
        }else if(score >= 80){
            return "B";
        }else if(score >= 70){
            return "C";
        }else if (score >= 60){
            return "D";
        }else{
            return "F";
        }
    }


    public void printInfo(){
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Score: " + getScore());
        System.out.println("Grade: " + getGrade());
    }
    
}
