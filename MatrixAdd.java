import java.util.Scanner;
class MatrixAdd {
    public static void main (String[] args) {
        Scanner in = new Scanner (System.in);
        int[][] a = new int[3][3];
        int[][] b = new int[3][3];
        int[][] sum = new int[3][3];
        System.out.print("Enter values of A : ");
        for (int i = 0; i < 3; i ++){
            for (int j=0; j<3; j++){
                a[i][j] = in.nextInt();
            }
        }
        System.out.print("Enter values of B : ");
        for (int i = 0; i < 3; i ++){
            for (int j=0; j<3; j++){
                b[i][j] = in.nextInt();
            }
        }
        for (int i = 0; i < 3; i ++){
            for (int j=0; j<3; j++){
                sum[i][j] = a[i][j] + b[i][j];
            }
        }
        System.out.println("Addition : ");
        for (int i = 0; i < 3; i ++){
            for (int j=0; j<3; j++){
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }
    }
}

    