import java.util.*;
public class Inverted_half_pyramid_with_numbers {
    public static void Half_pyrd_num(int N){
        for(int i=N;i>0;i--){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        Half_pyrd_num(N);
    }
}
