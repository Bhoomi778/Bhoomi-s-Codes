package ifelse;
import java.util.*;

public class Even {
    public static void main(String[] args) {
    //Write a program to find whether a number is even or odd

    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number : ");
    int num = sc.nextInt();

    if(num%2==0) {
        System.out.println("Even");
    }else{
        System.out.println("Odd");
    }
    }  
}
