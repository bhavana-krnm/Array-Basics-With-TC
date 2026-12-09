
import java.util.Scanner;
public class SlidingWindowBrute {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size:");
        int n=sc.nextInt();
        int[] a=new int[n];
        System.out.println("Enter elements:");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        System.out.println("Enter K:");
        int k=sc.nextInt();
        for(int i=0;i<=n-k;i++){
            int max=a[i];
            for(int j=i;j<i+k;j++){         //TIME COMPLEXITY = O(n*k)
                if(a[j]>max){
                    max=a[j];
                }
            }
            System.out.print(max+" ");
        }
    }
}