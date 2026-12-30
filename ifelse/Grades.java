package ifelse;
import java.util.*;

public class Grades {
    public static void main(String[] args) {
        //Write a program to input marks of five subjects Physics, Chemistry, Biology, mathematics, and computer 
        // Calculate percentages and grades according to following: 

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the marks of Physics : ");
        int a = sc.nextInt();

        System.out.println("Enter the marks of Chemistry : ");
        int b = sc.nextInt();

        System.out.println("Enter the marks of Biology : ");
        int c = sc.nextInt();

        System.out.println("Enter the marks of Mathematics : ");
        int d = sc.nextInt();

        System.out.println("Enter the marks of Computer : ");
        int e = sc.nextInt();

        if (a < 0 || a > 100 || b < 0 || b > 100 ||
            c < 0 || c > 100 || d < 0 || d > 100 ||
            e < 0 || e > 100) {

            System.out.println("Invalid Marks! Enter marks between 0 and 100.");
        } else {
            int sum = a + b + c + d + e;

            double percentage = sum / 5.0;

            System.out.println("Percentage = " + percentage);

            if (percentage >= 90) {
                System.out.println("Grade A");
            }
            else if (percentage >= 80) {
                System.out.println("Grade B");
            }
            else if (percentage >= 70) {
                System.out.println("Grade C");
            }
            else if (percentage >= 60) {
                System.out.println("Grade D");
            }
            else if (percentage >= 50) {
                System.out.println("Grade E");
            }
            else {
                System.out.println("Fail");
            }
        }
    }
}

