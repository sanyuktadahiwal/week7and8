import java.util.Scanner;
public class SpringSeason{
    public int Spring(int month, int day){
        if ((month == 3 && day >= 20) || (month == 4) || (month == 5) || (month == 6 && day <= 20)){
            return 1;
        } else {
            return 0; 
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter month (1-12): ");
        int month = sc.nextInt();
        System.out.print("Enter day (1-31): ");
        int day = sc.nextInt();
        SpringSeason ss = new SpringSeason();
        int result = ss.Spring(month, day);
        if (result==1){
            System.out.println("Its Spring Season.");
        } else{
            System.out.println("Its not Spring Season.");
        }
        sc.close();
    }
}