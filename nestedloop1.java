import java.util.Scanner;
class main nestedloop1{
    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);
        System.out.print("Enter num : ");
        int n = in.nextInt();
        sum = 0;
        for ( int i = 1; i <= n ; i ++){
            num=0;
            for (j = 1; j<=i; j++){
                num = num * 10;
                num = num + 9;
            }
            sum = sum + num;
        }
    }
}