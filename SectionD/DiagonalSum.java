package SectionD;

import java.util.Scanner;

public class DiagonalSum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[][] arr=new int[n][n];
        int sum=0;

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){           //TIME COMPLEXITY = O(n^2)
                arr[i][j]=sc.nextInt();
                if(i==j){
                    sum+=arr[i][j];
                }
            }
        }

        System.out.println("Diagonal Sum = "+sum);
    }
}
