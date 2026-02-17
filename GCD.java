import java.util.Scanner;
class GCD {
    public static void main(String[] args){
        Scanner in = new Scanner (System.in);
        System.out.print("Enter value of a : ");
        int a = in.nextInt();
        System.out.print("Enter value of b : ");
        int b = in.nextInt();
        while (a != 0){
            gcd = a % b;
            if ( b == 0 ){
                System.out.println("The gcd is : " + a);
            }
            else {
                System.out.println("Invalid input");
            }
        }
    }
    
}
