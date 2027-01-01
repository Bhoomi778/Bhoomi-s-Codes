package ifelse;
import java.util.*;

public class Rectangle {
    public static void main(String[] args) {
    //You are given two integers that are the length and breadth of the rectangle
    // Check whether the area or perimeter is greater     

    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the length of the rectangle : ");
    int l = sc.nextInt();
    System.out.println("Enter the breadth of the rectangle : ");
    int b = sc.nextInt();
    int area = l * b;
    int per = 2 * l + 2 * b;
    if(area > per) {
        System.out.println("Area is greater than perimeter");
    }else if(per > area) {
        System.out.println("Perimter is greater than area");
    }else{
        System.out.println("Perimter and area both are equal");
    }
    }   
}
