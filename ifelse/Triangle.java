package ifelse;
import java.util.*;

public class Triangle {
    public static void main(String[] args) {
    //Write a program to input all angles of a triangle 
    // check whether it is valid or not
    
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the first angle : ");
    int a = sc.nextInt();
    System.out.println("Enter the second angle : ");
    int b = sc.nextInt();
    System.out.println("Enter the third angle : ");
    int c = sc.nextInt();

    if(a>0 && b>0 && c>0 && a+b+c == 180) {
        System.out.println("It is a triangle");
    }else{
        System.out.println("It is not a triangle");
    }
    }  
}
