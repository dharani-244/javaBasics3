public class largeArray {
    public static void main(String[] args) {
        int[] arr={12,34,67,89,67,90};
        int max=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println(max);
    }
    
}
