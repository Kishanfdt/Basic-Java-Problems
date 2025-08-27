public class palin{
    public static void main(String[] args) {
        int n=121;
        int m=n;
        int rev=0;
        while(n>0){
            int r=n%10;
            rev=rev*10+r;
            n=n/10;
    }
        System.out.println(rev);
        if(rev==m){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not palindrome");
        }
    }
}