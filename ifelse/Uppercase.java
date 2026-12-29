package ifelse;
import java.util.*;

public class Uppercase {
    public static void main(String[] args) {
    //Write a program to check whether a character is uppercase or lowercase

    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the character : ");
    char ch = sc.next().charAt(0);
    if(ch >='A' && ch <='Z') {
        System.out.println(ch + " is an uppercase");
    }else if(ch >= 'a'&& ch <='z') {
        System.out.println(ch + " is a lowercase");
    }else{
        System.out.println("other character");
    }

    }

    
}
