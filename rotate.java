import java.util.Scanner;

class rotate{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr={20,30,40,50,10};
        int first=arr[arr.length-1];
         for(int i=arr.length-1;i>0;i--){
            arr[i]=arr[i-1];
            
         }
         arr[0]=first;
         for (int num :arr){
            System.err.print(num+" ");
         }
        
    }
}