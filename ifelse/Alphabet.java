package ifelse;
import java.util.*;

public class Alphabet {
    public static void main(String[] args) {
    //Write a program to check whether a given character is an alphabet or not
    
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the character : ");
        char ch = sc.next().charAt(0);

        if(ch>='A' && ch<= 'Z'|| ch>= 'a' && ch <= 'z') {
            System.out.println("It is an alphabet");
        }else{
            System.out.println("It is not an alphabet");
        }
    } 
}
