import java.util.Scanner;

public class AvgOfArray {
     public static void main(String[] args) {
        System.out.println("Enter length of array:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter array elements:");
        for(int j=0;j<arr.length;j++){                          //TIME COMPLEXITY = O(n)
            arr[j]=sc.nextInt();
        }
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        System.out.println("Sum of elements = "+sum);
        double avg=sum/n;
        System.out.println("Avg of Array = "+avg);
     }
}
