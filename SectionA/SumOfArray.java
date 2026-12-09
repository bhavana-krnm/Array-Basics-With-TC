import java.util.Scanner;

public class SumOfArray {
     public static void main(String[] args) {
        System.out.println("Enter length of array:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter array elements:");
        for(int j=0;j<arr.length;j++){
            arr[j]=sc.nextInt();
        }
        int sum=0;                                          //TIME COMPLEXITY = O(n)
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        System.out.println("Sum of elements = "+sum);
    }
}
