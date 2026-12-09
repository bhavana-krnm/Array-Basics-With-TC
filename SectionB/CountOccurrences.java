package SectionB;

import java.util.Scanner;

public class CountOccurrences {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length of array:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter number:");
        int key=sc.nextInt();
        int count=0;
        for(int i=0;i<n;i++){        //TIME COMPLEXITY = O(n)
            if(arr[i]==key){
                count++;
            }
        }
        System.out.println("Occurrences = "+count);
    }
}