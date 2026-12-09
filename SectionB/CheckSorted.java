package SectionB;

import java.util.*;

public class CheckSorted {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length of array:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        boolean sorted=true;
        for(int i=0;i<n;i++){                           //TIME COMPLEXITY = O(n)
            arr[i]=sc.nextInt();
            if(i>0 && arr[i]<arr[i-1]){
                sorted=false;
            }
        }
        if(sorted){
            System.out.println("Array is sorted");
        }
        else{
            System.out.println("Array is not sorted");
        }
    }
}
