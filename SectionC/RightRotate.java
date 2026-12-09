package SectionC;

import java.util.Scanner;

public class RightRotate {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        int k=sc.nextInt();
        k=k%n;

        for(int i=0;i<k;i++){
            int last=arr[n-1];              //TIME COMPLEXITY = O(n*k)
            for(int j=n-1;j>0;j--){
                arr[j]=arr[j-1];
            }

            arr[0]=last;
        }

        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}