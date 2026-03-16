import java.util.*;
public class Number_Pyramid {
    public static void Number(int N){
        for(int i=1;i<=N;i++){
            //spaces
            for(int j=1;j<=N-i+1;j++){
                System.out.print(" ");
            }
            //pyramid
            for(int j=1;j<=i;j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        Number(N);
    }
}
