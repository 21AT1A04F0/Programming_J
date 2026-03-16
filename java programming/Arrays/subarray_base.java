import java.util.*;
public class subarray_base {
    public static void subarray(int[] arr){
        int N = arr.length;
        System.out.println("The subarrays are = ");
        int total=0;
        for(int i=0;i<N;i++){
            for(int j=i;j<N;j++){
                for(int k=i;k<=j;k++){
                    System.out.print(arr[k]+" ");
                }
                System.out.println();
                total++;
            }
            System.out.println();
        }
        System.out.println("Toatal subarrays are = "+total);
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
        subarray(arr);
    }
}
