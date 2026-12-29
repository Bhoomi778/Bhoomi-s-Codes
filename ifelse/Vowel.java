package ifelse;
import java.util.*;

public class Vowel {
    public static void main(String[] args) {
        //Write a program to input any alphabet and check whether it is vowel or consonant
     
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an alphabet : ");
        char ch = sc.next().charAt(0);
        char lower = Character.toLowerCase(ch);
        if(ch== 'a' || ch =='e' || ch =='i'|| ch == 'o'|| ch == 'u') {
            System.out.println(ch + " is a vowel");
        }else{
            System.out.println(ch + " is consonant");
        }
    } 
}
