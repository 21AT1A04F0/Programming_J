import java.util.*;
public class BCD {
    public static int bnrytodeml(int N){
        int x=0,i=0;
        while(N>0){
            int j = N%10;
            x+=j*Math.pow(2,i++);
            N/=10;
        }
        return x;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        do{
            int decimal = bnrytodeml(N);
            System.out.println(decimal);
            N = sc.nextInt();
        }
        while(N!=-1);
    }
}
