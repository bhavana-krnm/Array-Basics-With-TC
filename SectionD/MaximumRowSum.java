package SectionD;

import java.util.Scanner;

public class MaximumRowSum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt(),c=sc.nextInt();
        int[][] arr=new int[r][c];
        int maxSum=Integer.MIN_VALUE,row=0;

        for(int i=0;i<r;i++){
            int sum=0;
            for(int j=0;j<c;j++){           //TIME COMPLEXITY = O(r*c)
                arr[i][j]=sc.nextInt();
                sum+=arr[i][j];
            }

            if(sum>maxSum){
                maxSum=sum;
                row=i;
            }
        }

        System.out.println("Row = "+(row+1));
        System.out.println("Maximum Sum = "+maxSum);
    }
}