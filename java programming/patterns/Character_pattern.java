import java.util.*;
public class Character_pattern {
    public static void charpattern(int N){
        char ch = 'A';
        for(int i=0;i<N;i++){
            for(int j=0;j<=i;j++){
                System.out.print(ch++);
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        charpattern(N);
    }
}
