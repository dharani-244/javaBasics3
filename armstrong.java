import java.util.Scanner;

public class armstrong {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        int num=n;
        while(n>0){
            int digit=n%10;
            sum+=digit*digit*digit;
            n=n/10;
            
    }
    System.out.println(sum);
    if(sum==num){
        System.out.println("armstrong");
    }
    else{
        System.out.println("not armstrong");
    }
}
    
}
