import java.util.Scanner;
class numtri {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the num : ");
        int n = in.nextInt();
        for( int i = 1; i <= n; i++){
            for( int j = i; j < n; j++){
                System.out.print(" ");
            }
            for (  int k = 1; k <= i ; k++){
                System.out.print(k + " ");
            }
            for ( int l = i - 1; l >= 1; l--){
                System.out.print(l + " ");
            }
            System.out.println();
        }
        
    }
}