import java.util.Scanner;

public class SmallestElement {
    public static void main(String[] args) {
        System.out.println("Enter length of array:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter array elements:");
        for(int j=0;j<arr.length;j++){
            arr[j]=sc.nextInt();
        }
        int smallest=arr[0];
        for(int i=0;i<arr.length;i++){                          //TIME COMPLEXITY = O(n)
            if(arr[i]<smallest){
                smallest=arr[i];
            }
        }
        System.out.println("Smallest element = "+smallest);
    }
}