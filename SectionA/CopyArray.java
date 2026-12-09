import java.util.Scanner;

public class CopyArray {
    public static void main(String[] args) {
        System.out.println("Enter length of array:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        int[] copy=new int[n];
        System.out.println("enter array elements:");
        for(int j=0;j<arr.length;j++){
            arr[j]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            copy[i]=arr[i];
        }
        System.out.println("Copied array:");            //TIME COMPLEXITY = O(n)
        for(int i=0;i<copy.length;i++){
            System.out.print(copy[i]+" ");
        }
    }
}