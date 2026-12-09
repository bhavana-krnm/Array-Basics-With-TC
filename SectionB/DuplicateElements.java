package SectionB;

import java.util.*;

public class DuplicateElements {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length of array:");               //TIME COMPLEXITY = O(n)
        int n=sc.nextInt();
        int[] arr=new int[n];
        HashSet<Integer> seen=new HashSet<>();
        HashSet<Integer> duplicate=new HashSet<>();
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(!seen.add(arr[i])){
                duplicate.add(arr[i]);
            }
        }
        System.out.println("Duplicate elements = "+duplicate);
    }
}
