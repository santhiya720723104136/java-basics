import java.util.Scanner;
public class multi{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n, i;
        System.out.println("Enter your num : ");
        n = in.nextInt();
        for(i = 1; i <= 10; i++){
            System.out.println(i + "*" + n + "=" + i*n);
        }
    }
}