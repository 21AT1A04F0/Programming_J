import java.util.*;
public class Trapping_Rain_water{
    public static int total_trapped_water(int[] arr, int N){
        int leftMax[] = new int[N];
        int rightMax[] = new int[N];
        leftMax[0] = arr[0];
        rightMax[N-1] = arr[N-1];
        for(int i=1;i<N;i++){
            leftMax[i]=Math.max(leftMax[i-1],arr[i]);
            rightMax[N-i-1]=Math.max(rightMax[N-i],arr[N-i-1]);
        }
        int trap_water = 0;
        for(int i=0;i<N;i++){
            int currsum = (Math.min(leftMax[i],rightMax[i]))-arr[i];
            if(currsum>0){
                trap_water+=currsum;
            }
        }
        return trap_water;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for(int i=0;i<N;i++){
            arr[i]=sc.nextInt();
        }
        int trap_water = total_trapped_water(arr,N);
        System.out.println(trap_water);
    }
}