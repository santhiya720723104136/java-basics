import java.util.Scanner;
class FibonacciArray {
    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);
System.out.print("Enter n : ");
int n = in.nextInt();
        int[] a = new int[15];
        a[0] = 0;
        a[1] = 1;
        int sum = a[0] + a[1];
        for(int i = 2; i <= n; i++){
            a[i] = a[i - 1] + a[i - 2];
            sum = sum + a[i];  
        }
        for(int i = 0; i < n; i ++){
        System.out.print(a[i] + " ");
        }
    }
}

        