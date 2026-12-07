import java.util.HashSet;

class hash{
    public static void main(String[] args) {
        int[] a={12,4,5,3,2,4,5,6,9};
        HashSet<Integer> s=new HashSet<>();
        for(int arr: a){
            s.add(arr);
            
        }
        System.out.println(s);
    }
}