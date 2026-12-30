package ifelse;
import java.util.*;

public class Tri1 {
    public static void main(String[] args) {
    //Write a program to check whether the triangle is equilateral, isosceles or scalene triangle
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the first side : ");
    int a = sc.nextInt();
    System.out.println("Enter the second side : ");
    int b = sc.nextInt();
    System.out.println("Enter the third side : ");
    int c = sc.nextInt();

    if(a<=0 || b<=0 || c<=0) {
      System.out.println("Invalid sides");
    }else if(a + b <= c || a + c <= b || b + c <= a) {
      System.out.println("This is not a  triangle");
    }else if(a==b && b==c) {
      System.out.println("This is an equailateral traingle");
    }else if(a==b || b==c || c==a) {
      System.out.println("This is an isosceles traingle");
    }else if(a!=b && b!=c && c!=a) {
      System.out.println("This is a scalene traingle");
    }
    } 
}
