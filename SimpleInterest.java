import java.util.Scanner;
public class SimpleInterest {
    public double calculation(double principal, double rate, double time){
        return (principal * rate * time) / 100;
    }
    public static void  main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the principal amount:");
        double principal = sc.nextDouble();
        System.out.println("Enter the rate of interest:");
        double rate = sc.nextDouble();
        System.out.println("Enter the time in years:");
        double time = sc.nextDouble();
        double simpleInterest = new SimpleInterest().calculation(principal, rate, time);
        System.out.println("The Simple Interest is: " + simpleInterest + "for Principal " + principal + ", Rate of interest " + rate + ", and Time " + time);
        sc.close();
    }
}