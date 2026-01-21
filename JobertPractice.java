package jobertpractice;
import java.util.Scanner;

public class JobertPractice {

   
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        try{
        Student student1 = new Student();
        System.out.println("Input the Student1 Info ");
        System.out.println("-----------------------------");
        System.out.print("Name: ");
        student1.name = scan.nextLine();
        System.out.print("Age: ");
        student1.age = scan.nextInt();
        scan.nextLine();
        System.out.print("Course: ");
        student1.course = scan.nextLine();
        
        System.out.println();
        
        Student student2 = new Student();
        System.out.println("Input the Student2 Info ");
        System.out.println("-----------------------------");
        System.out.print("Name: ");
        student2.name = scan.nextLine();
        System.out.print("Age: ");
        student2.age = scan.nextInt();
        scan.nextLine();
        System.out.print("Course: ");
        student2.course = scan.nextLine();
        
        student1.displayInfo();
        student2.displayInfo();
        }catch(Exception e){
            System.out.println("AGE must be a number! ");
        }
        scan.close();
    }
    
}
