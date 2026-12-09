import java.util.Scanner;

class PrintArray{
    public static void main(String[] args) {
        System.out.println("Enter length of array:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter array elements:");                //TIME COMPLEXITY = O(n)
        for(int j=0;j<arr.length;j++){
            arr[j]=sc.nextInt();
        }
        System.out.println("All elements:");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
