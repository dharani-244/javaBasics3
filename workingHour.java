import java.util.Scanner;

public class workingHour {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter checkin time(railway timefytg) :");
        int checkin=sc.nextInt();
        System.out.println("enter checkout time(railway time) :");
        int checkout=sc.nextInt();
        //int mcheckin=checkin%60;
        //int mcheckout=checkout%60;
        int total=checkout-checkin;
        System.out.println(total/100+"hours");
        System.out.println(total%100+"minutes");
              

    } 
}
