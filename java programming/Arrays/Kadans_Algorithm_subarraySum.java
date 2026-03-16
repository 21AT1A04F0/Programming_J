import java.util.*;
public class Kadans_Algorithm_subarraySum {
    public static int kadans(int[] arr){
        int max_sum = Integer.MIN_VALUE;
        int currsum = 0;
        for(int i=0;i<arr.length;i++){
            int cs = currsum+arr[i];
            if(cs<0){
                cs=0;
            }
            max_sum = Math.max(max_sum,currsum);
        }
        if(max_sum==0){
            for(int i=0;i<arr.length;i++){
                max_sum = Math.max(arr[i],max_sum);
            }
        }
        return max_sum;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for(int i=0;i<N;i++){
            arr[i] = sc.nextInt();
        }
        int max_sum = kadans(arr);
    }
}
