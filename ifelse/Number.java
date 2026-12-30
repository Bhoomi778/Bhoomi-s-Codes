package ifelse;
import java.util.*;

public class Number {
    public static void main(String[] args) {
    //Write a Java program that accepts three numbers and
    //checks whether all numbers are equal or not
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the first number : ");
    int a = sc.nextInt();
    System.out.println("Enter the second number : ");
    int b = sc.nextInt();
    System.out.println("Enter the third number : ");
    int c = sc.nextInt();

    if(a==b && b==c) {
        System.out.println("All three numbers are equal");
    }else if(a==b || b==c || c==a) {
        System.out.println("Two numbers are equal");
    }else{
        System.out.println("None of them are equal");
    }
  }
}
