public class averageArray {
    public static void main(String[] args) {
        int[] arr={12,45,34,78,4,5,6,7};
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        double ang=sum/arr.length;
        System.out.println(sum);
        System.out.println(ang);
    }
    
}
