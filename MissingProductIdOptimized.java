import java.util.Scanner;

public class MissingProductIdOptimized {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length of array:");
        int n=sc.nextInt();
        int[] a=new int[n-1];

        System.out.println("Enter elements:");
        int sum=0;
        for(int i=0;i<a.length;i++){            //TIME COMPLEXITY = O(n)
            a[i]=sc.nextInt();
            sum=sum+a[i];
        }

        int expected=n*(n+1)/2;
        int missing=expected-sum;

        System.out.println("Missing ID: "+missing);
    }
}