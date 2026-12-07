public class found {
 public static void main(String[] args) {
    int[] a={1,4,3,3,6,2,40,8};
    int s=3;
    boolean found=false;
    for(int i=0;i<a.length;i++){
        if(a[i]==s){
            found=true;
            break;
        }
        

    }
    if(found){
        System.out.println("element found");
    }else{
        System.out.println("not found");
    }
 }   
}
