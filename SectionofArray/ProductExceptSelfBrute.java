import java.util.Scanner;
public class ProductExceptSelfBrute{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size:");
        int n=sc.nextInt();
        int[] a=new int[n];
        int[] b=new int[n];
        System.out.println("Enter elements:");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            int product=1;
            for(int j=0;j<n;j++){           //TIME COMPLEXITY = O(n^2)
                if(i!=j){
                    product=product*a[j];
                }
            }
            b[i]=product;
        }
        for(int i=0;i<n;i++){
            System.out.print(b[i]+" ");
        }
    }
}