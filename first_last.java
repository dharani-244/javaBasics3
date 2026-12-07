import java.util.Scanner;

public class first_last {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int lastDigit=n%10;
       
        while(n>=10){
            n=n/10;
        }
         int first=n;
        System.out.println(first);
        System.out.println(lastDigit);
        
    }
    
}
