import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {
        System.out.println("Enter length of array:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter array elements:");
        for(int j=0;j<arr.length;j++){
            arr[j]=sc.nextInt();
        }
        System.out.println("Array in reverse order:");                  //TIME COMPLEXITY = O(n)
        for(int i=arr.length-1;i>=0;i--){
            System.out.print(arr[i]+" ");
        }
    }
}