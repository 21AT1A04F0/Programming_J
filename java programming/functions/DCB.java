import java.util.*;
public class DCB {
    public static int decToBinn(int num){
        int Binn = 0;
        int pos = 1;
        while(num>0){
            if(num%2!=0){
                Binn+=pos;
            }
            pos*=10;
            num/=2;
        }
        return Binn;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        do{
            int decNum = decToBinn(N);
            System.out.println(decNum);
            N = sc.nextInt();
        }while(N!=-1);
    }
}
