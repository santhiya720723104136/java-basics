import java.util.Scanner;

class Electricity {
    public static void main(String[] args) {
        float n, a;
        Scanner in = new Scanner(System.in);

        System.out.println("Enter units : ");
        n = in.nextFloat();

        if (n <= 100) {
            a = n;
            System.out.print(a);
        }
        else if (n >= 101 && n <= 200) {
            a = n * 2;
            System.out.print(a);
        }
        else if (n >= 201 && n <= 300) {
            a = n * 3;
            System.out.print(a);
        }
        else {   // n > 300
            a = n * 5;
            System.out.print(a);
        }
    }
}