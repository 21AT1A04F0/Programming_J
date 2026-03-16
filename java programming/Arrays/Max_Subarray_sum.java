import java.util.*;
public class Max_Subarray_sum {
    public static int Maxsubarray(int[] arr){
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                int currsum=0;
                for(int k=i;k<=j;k++){
                    currsum+=arr[k];
                }
                max = Math.max(currsum,max);
                min = Math.min(min,currsum);
            }
        }
        System.out.println("Minimum subarray sum = "+min);
        return max;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array: ");
        int N = sc.nextInt();
        int[] arr = new int[N];
        System.out.print("Enter the array elements = ");
        for(int i=0;i<N;i++){
            arr[i] = sc.nextInt();
        }
        int Max = Maxsubarray(arr);
        System.out.println("Maximum subarray sum = "+Max);
    }
}
