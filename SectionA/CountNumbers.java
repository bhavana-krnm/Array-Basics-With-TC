import java.util.Scanner;

public class CountNumbers {
    public static void main(String[] args) {
        System.out.println("Enter length of array:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter array elements:");
        for(int j=0;j<arr.length;j++){
            arr[j]=sc.nextInt();
        }
        int positive=0,negative=0,zero=0;                   //TIME COMPLEXITY = O(n)
        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
                positive++;
            }
            else if(arr[i]<0){
                negative++;
            }
            else{
                zero++;
            }
        }
        System.out.println("Positive count = "+positive);
        System.out.println("Negative count = "+negative);
        System.out.println("Zero count = "+zero);
    }
}