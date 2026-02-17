import java.util.Scanner;

class InterchangeRows {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int[][] A = new int[3][3];

        System.out.println("Enter matrix values:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                A[i][j] = in.nextInt();
            }
        }
        for (int j = 0; j < 3; j++) {
            int temp = A[0][j];
            A[0][j] = A[2][j];
            A[2][j] = temp;
        }

        System.out.println("Matrix after interchange:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(A[i][j] + " ");
            }
            System.out.println();
        }
    }
}
