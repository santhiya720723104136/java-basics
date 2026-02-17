import java.util.Scanner;
class fibo{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int fact = 1, n;
        System.out.println("Enter your num:");
        n = in.nextInt();
        for(int i = 1; i <= n; i++){
            fact = fact * i;
        }
        System.out.println(fact);
    }
}