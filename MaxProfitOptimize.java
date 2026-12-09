import java.util.Scanner;

public class MaxProfitOptimize {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length of array:");
        int n=sc.nextInt();
        int[] a=new int[n];
        
        System.out.println("Enter elements:");
        for(int i=0;i<a.length;i++){
            a[i]=sc.nextInt();
        }

        int maxSum = a[0];
        int currentSum = a[0];
        int start=0,end=0,temp=0;
        for (int i = 1; i < n; i++) {
            if (currentSum < 0) {
                currentSum = a[i];
                temp=i;
            } else {
                currentSum += a[i];
            }
            if (currentSum > maxSum) {              //TIME COMPLEXITY = O(n)
                 maxSum = currentSum;
                 start = temp;
                 end = i;
            }

        }
        
        System.out.println("Maximum Profit: " + maxSum);
        System.out.print("Subarray: [");
        for (int i = start; i <= end; i++) {
            System.out.print(a[i]);
            if (i < end) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
