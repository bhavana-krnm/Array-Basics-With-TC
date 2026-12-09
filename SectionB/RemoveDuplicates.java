package SectionB;

import java.util.*;

public class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length of array:");
        int n=sc.nextInt();
        LinkedHashSet<Integer> set=new LinkedHashSet<>();           //TIME COMPLEXITY = O(n)
        for(int i=0;i<n;i++){
            set.add(sc.nextInt());
        }
        System.out.println("Unique elements = "+set);
    }
}
