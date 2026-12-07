public class secondArray {
    public static void main(String[] args) {
        int[] arr={10,4,56,78,90};
        int lar=arr[0];
        int secondlar=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>lar){
                secondlar=lar;
                lar=arr[i];
            }
        }
        System.out.println(secondlar);
    }
    
}
