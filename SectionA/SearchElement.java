import java.util.Scanner;

public class SearchElement {
    public static void main(String[] args) {
        System.out.println("Enter length of array:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter array elements:");
        for(int j=0;j<arr.length;j++){
            arr[j]=sc.nextInt();
        }
        System.out.println("Enter element to search:");
        int key=sc.nextInt();
        int index=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                index=i;
                break;
            }
        }
        if(index==-1){                                                      //TIME COMPLEXITY = O(n)
            System.out.println("Element found at index = "+index);
        }
        else{
            System.out.println("Element not found");
        }
    }
}