public class ams{
    public static void main(String[] args) {
        int n=153;
        int m=n;
        int sum=0;
        int d = String.valueOf(n).length();
        while(n>0){
            int r=n%10;
            sum=sum+(int)Math.pow(r,d);
            n=n/10;
        }
        if(sum==m){
            System.out.println("armstrong");
        }
        else{
            System.out.println("not armstrong");
        }
    }
}