import java.util.*;
public class FLOYDS_Triangle {
    public static void Ftriangle(int N){
        int num = 1;
        for(int i=0;i<N;i++){
            for(int j=0;j<=i;j++){
                System.out.print(num++ +" ");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        Ftriangle(N);
    }
}
