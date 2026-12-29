package ifelse;
import java.util.*;

public class Largest {
    public static void main(String[] args) {
        //Take three integers and print the largest
        //Also handle the case where all three are equal

    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the value of a : ");
    int a = sc.nextInt();
    System.out.println("Enter the value of b : ");
    int b = sc.nextInt();
    System.out.println("Enter the value of c : ");
    int c = sc.nextInt();

    if(a>b && a>c) {
        System.out.println(a + " is largest");
    }else if(b>a && b>c) {
        System.out.println(b + " is largest");
    }else if(c>a && c>b) {
        System.out.println(c + " is largest");
    }else{
        System.out.println("All three numbers are equal");
    }

    }

    
}
