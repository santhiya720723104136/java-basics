import java.util.Scanner;
class TwoDArray {
    public static void main (String[] args) {
        Scanner in = new Scanner (System.in);
        int [][] a = new int [3][3];
        System.out.print("Enter the values : ");
        for (int i = 0; i < 3; i ++){
            for (int j = 0; j < 3; j ++){
                a[i][j]= in.nextInt();
            }
        }
        System.out.println("Matrix : ");
        for (int i = 0; i < 3; i ++) {
            for (int j = 0; j < 3; j ++){
                System.out.println((a[i] + [j]) + " ");
            }
            System.out.println();
        }
        
    }
}