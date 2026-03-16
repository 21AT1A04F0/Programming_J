import java.util.*;
public class prefix_sum_subarray {
    public static int prefix_max_sum(int[] arr){
        int max_sum = Integer.MIN_VALUE;
        int prefix[] = new int[arr.length];
        prefix[0] = arr[0];
        for(int i=1;i<arr.length;i++){
            prefix[i] = arr[i]+prefix[i-1];
        }
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                int currsum = (i==0)?prefix[j]:prefix[j]-prefix[i-1];
                max_sum = Math.max(currsum,max_sum);
            }
        }
        return max_sum;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int arr[] = new int[N];
        for(int i=0;i<N;i++){
            arr[i]=sc.nextInt();
        }
        int max_sum = prefix_max_sum(arr);
        System.out.println(max_sum);
    }
}
