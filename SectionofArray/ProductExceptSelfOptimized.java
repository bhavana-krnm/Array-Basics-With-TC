import java.util.Scanner;
public class ProductExceptSelfOptimized{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size:");
        int n=sc.nextInt();
        int[] a=new int[n];
        System.out.println("Enter elements:");
        long[] b=new long[n];
        for(int i=0;i<n;i++){       //TIME COMPLEXITY = O(n)
            a[i]=sc.nextInt();
        }
        long product=1;
        for(int i=0;i<n;i++){
            b[i]=product;
            product*=a[i];
        }
        product=1;
        for(int i=n-1;i>=0;i--){
            b[i]*=product;
            product*=a[i];
        }
        for(int i=0;i<n;i++){
            System.out.print(b[i]+" ");
        }
    }
}