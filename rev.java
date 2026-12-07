public class rev {
    public static void main(String[] args) {
        String str="hello";
        String rev="";
        for(int s=str.length()-1;s>=0;s--){
            rev+=str.charAt(s);
        }
        System.out.println(rev);
    }
    
}
