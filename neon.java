public class neon {
    public static void main(String[] args) {
        int n=5;
        int sum=0;
        int temp=n*n;
        while(temp>0){
            int r=temp%10;
            sum=sum+r;
            temp=temp/10;
        }
        if(sum==n){
            System.out.println("neon number");
        }
        else{
            System.out.println("not neon number");
        }
    }
}
