import java.util.Scanner;
class Marks {
    public static void main(String[] args) {
        int n;
        Scanner in = new Scanner(System.in);
        System.out.print("Enter your mark : ");
        n = in.nextInt();
        if (n >= 50)
            System.out.println("You are pass");
        else
            System.out.println("You are fail");
    }
    
}
