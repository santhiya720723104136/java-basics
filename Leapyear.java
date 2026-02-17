
import java.util.Scanner;

class Leapyear {
    public static void main(String[] args){
        int yr;
        Scanner in = new Scanner(System.in);
        yr = in.nextInt();
        if (((yr % 4 == 0) && (yr % 100 != 0)) || (yr % 400 == 0));
        System.out.print("It is leap year");
        else
        System.out.print("It is not a leap year");
    }

    
}
