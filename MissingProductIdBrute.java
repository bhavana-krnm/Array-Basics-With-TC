import java.util.Scanner;

public class MissingProductIdBrute {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length of array:");
        int n=sc.nextInt();
        int[] a=new int[n-1];
        System.out.println("Enter elements:");
        for(int i=0;i<a.length;i++){
            a[i]=sc.nextInt();
        }

        for(int i=1;i<n;i++){
            boolean found=false;
            for(int j=0;j<a.length;j++){          //TIME COMPLEXITY = O(n^2)
                if(i==a[j]){
                    found=true;
                    break;
                }
            }
        if(!found){
                System.out.println("Missing ID: "+i);
                break;
            }
        }
    }
}
