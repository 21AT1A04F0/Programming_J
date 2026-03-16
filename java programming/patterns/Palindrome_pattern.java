import java.util.*;
public class Palindrome_pattern {
    public static void Palindrome(int N){
        for(int i=1;i<=N;i++){
            //spaces
            for(int j=1;j<=N-i;j++){
                System.out.print(" ");
            }
            //left side
            for(int j=N;j>0;j--){
                if(j<=i){
                    System.out.print(j);
                }
            }
            for(int j=2;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        Palindrome(N);
    }
}
