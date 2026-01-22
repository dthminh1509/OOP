import java.util.*;

public class Main{
    public static boolean Perfect(int n){
        if(n<=1) return false;
        int sum=0;
        for(int i=1;i<=n/2;i++){
            if(n%i==0) sum+=i;
        }
        return sum==n;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=1;i<n;i++){
            if(Perfect(i)) System.out.print(i+" ");
        }
        sc.close();
    }
}