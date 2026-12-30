package ifelse;
import java.util.*;

public class Days {
    public static void main(String[] args) {
    //Write a Java program to find days in a month 
    //(Take input of Year and month number)
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the year : ");
    int year = sc.nextInt();
    System.out.println("Enter the month number : ");
    int mon = sc.nextInt();

    if(mon < 1|| mon > 12) {
        System.out.println("Invalid month");
    }else if(mon == 2 ) {
        if(year%400==0 || year%4==0 && year%100!=0) {
            System.out.println(mon + " has 29 days");
        }else{
            System.out.println(mon + " has 28 days");
        }
    }else if(mon == 1 || mon == 3 || mon == 5 || mon == 7 || mon == 8 || mon == 10 || mon == 12) {
        System.out.println(mon + " has 31 days");
    }else if(mon == 4 || mon == 6 || mon == 9 || mon == 11) {
        System.out.println( mon + " has 30 days");
    }else{
        System.out.println("Invalid");
    }
    }   
}
