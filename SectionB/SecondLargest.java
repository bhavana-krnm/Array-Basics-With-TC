package SectionB;

import java.util.Scanner;

public class SecondLargest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length of array:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter elements:");
        int max=Integer.MIN_VALUE,second=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(arr[i]>max){
                second=max;
                max=arr[i];
            }
            else if(arr[i]>second && arr[i]!=max){          //TIME COMPLEXITY = O(n)
                second=arr[i];
            }
        }
        System.out.println("Second largest = "+second);
    }
}