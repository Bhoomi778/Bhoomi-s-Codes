package ifelse;
import java.util.*;

public class Steel {
    public static void main(String[] args){
    //Steel grading based on hardness , carbon content and tensile strength

    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the hardness of steel : ");
    double h = sc.nextDouble();
    System.out.println("Enter the carbon content : ");
    double c = sc.nextDouble();
    System.out.println("Enter the tensile strength : ");
    double t = sc.nextDouble();

    boolean a = h > 50;
    boolean b = c < 0.7;
    boolean d = t > 5600;

    if(a && b && d) {
        System.out.println("Grade 10");
    }else if( a && b ) {
        System.out.println("Grade 9");
    }else if( b && d ) {
        System.out.println("Grade 8");
    }else if( a && d ) {
        System.out.println("Grade 7");
    }else if( a || b || d) {
        System.out.println("Grade 6");
    }else{
        System.out.println("Grade 5");
    }
} 
}
