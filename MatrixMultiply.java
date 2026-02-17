import java.util.Scanner;
class MatrixMultiply{
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.println("Enter rows of matrix A: ");
        int r1=in.nextInt();
        int[][] a=new int[r1][];
        for(int i=0; i<r1; i++){
            System.out.println("Enter columns of matrix A: ");
            int c=in.nextInt();
            a[i]=new int[c];
             System.out.println("Enter values: ");
            for(int j=0; j<c; j++){
                a[i][j]=in.nextInt();
            }
        }
        System.out.println("Enter rows of matrix B: ");
        int r2=in.nextInt();
        int[][] b=new int[r2][];
        for(int i=0; i<r2; i++){
            System.out.println("Enter columns of matrix B: ");
            int c =in.nextInt();
            b[i]=new int[c];
            for(int j=0; j<c; j++){
                b[i][j]=in.nextInt();
            }
        }
        int col1=a[0].length;
        int col2=b[0].length;
        int[][] c=new int[r1][col2];
        for(int i=0; i<r1; i++){
            for(int j=0; j<col2; j++){
                for(int k=0; k<col1; k++){
                    c[i][j]+=a[i][k]*b[k][j];
                }
            }
        }
        for(int i=0; i<r1; i++){
            for(int j=0; j<col2; j++){
                System.out.print(c[i][j]+" ");
            }
            System.out.println();
        }
    }
}