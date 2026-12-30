package ifelse;
import java.util.*;

public class Age {
    public static void main(String[] args) {
    //If the ages of Ram, Shyam and Ajay are input through the keyboard
    // write a program to determine the youngest of the three

    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the age of Ram : ");
    int r = sc.nextInt();
    System.out.println("Enter the age of Shyam : ");
    int s = sc.nextInt();
    System.out.println("Enter the age of Ajay : ");
    int a = sc.nextInt();

    if(r<s && r<a) {
        System.out.println("Ram is the youngest");
    }else if(s<r && s<a) {
        System.out.println("Shyam is the youngest");
    }else if(a<r && a<s) {
        System.out.println("Ajay is the youngest");
    }else if(r==s && s==a){
        System.out.println("All are of same age");
    }else{
        System.out.println("Two people have the same youngest age");
    }
  } 
}
