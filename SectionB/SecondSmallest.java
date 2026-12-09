package SectionB;

import java.util.Scanner;

public class SecondSmallest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length of array:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter elements:");
        int min=Integer.MAX_VALUE,second=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(arr[i]<min){             //TIME COMPLEXITY = O(n)
                second=min;
                min=arr[i];
            }
            else if(arr[i]<second && arr[i]!=min){
                second=arr[i];
            }
        }
        System.out.println("Second Smallest = "+second);
    }
}