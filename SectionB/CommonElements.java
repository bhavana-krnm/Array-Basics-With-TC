package SectionB;

import java.util.*;

public class CommonElements {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first array length:");
        int n=sc.nextInt();
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<n;i++){
            set.add(sc.nextInt());
        }
        System.out.println("Enter second array length:");           //TIME COMPLEXITY = O(m+n)
        int m=sc.nextInt();
        HashSet<Integer> common=new HashSet<>();
        for(int i=0;i<m;i++){
            int num=sc.nextInt();
            if(set.contains(num)){
                common.add(num);
            }
        }
        System.out.println("Common elements = "+common);
    }
}