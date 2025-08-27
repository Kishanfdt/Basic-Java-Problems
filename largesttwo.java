import java.util.*;
public class largesttwo{
    public static void main(String[]args){
        Scanner ms=new Scanner(System.in);
        int n=ms.nextInt();
        int m=ms.nextInt();
        if(n>m){
            System.out.println(n+" "+m);
        }
        else{
            System.out.println(m+" "+n);
        }
        ms.close();
    }
}