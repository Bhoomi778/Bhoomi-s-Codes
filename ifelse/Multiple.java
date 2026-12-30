package ifelse;
import java.util.*;

public class Multiple {
    public static void main(String[] args) {
    // Write a Java program to check whether the given integer is a multiple of 5 and 7 

    Scanner sc = new Scanner(System.in);
    System.out.println("Enter an integer : ");
    int i = sc.nextInt();
    if(i%5==0 && i%7==0) {
        System.out.println(i+" is a multiple of 5 and 7");
    }else if(i%5==0 && i%7!=0) {
        System.out.println(i+" is a multiple of 5 but not 7");
    }else if(i%7==0 && i%5!=0) {
        System.out.println(i+" is a multiple of 7 but not 5");
    }else{
        System.out.println(i+" is not a multiple of 5 and 7");
    }
    } 
}
