package SectionB;

import java.util.*;

public class MissingNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter N:");
        int n=sc.nextInt();
        int sum=n*(n+1)/2;
        for(int i=0;i<n-1;i++){                         //TIME COMPLEXITY = O(n)
            sum=sum-sc.nextInt();
        }
        System.out.println("Missing number = "+sum);
    }
}
