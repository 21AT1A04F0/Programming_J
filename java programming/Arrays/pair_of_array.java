import java.util.*;
public class pair_of_array {
    public static void pairArray(int[] arr){
        System.out.println("The pairs of array: ");
        int tp = 0;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                System.out.print("("+arr[i]+","+arr[j]+") ");
                tp++;
            }
            System.out.println();
        }
        System.out.println("Toatal number of pairs in an Array is = "+tp);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array: ");
        int N = sc.nextInt();
        int arr[] = new int[N];
        System.out.print("Enter the array Elements: ");
        for(int i=0;i<N;i++){
            arr[i] = sc.nextInt();
        }
        pairArray(arr);
    }
}
