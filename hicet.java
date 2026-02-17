import java.util.Scanner;
class hicet {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the no of students placed in cse:");
        int cse = in.nextInt();
        System.out.print("Enter the no of students placed in ece:");
        int ece = in.nextInt();
        System.out.print("Enter the no of students placed in mech:");
        int mech = in.nextInt();
        if((cse < 0) || (ece < 0) || (mech <0)){
            System.out.print("Input is invalid");
        }
        else if ((cse == ece) && (ece == mech) && (cse == mech)){
            System.out.print("None of the department has got the highest placement.");
        }
        else if (cse>ece){
            if(cse>mech){
                System.out.print("Highest placement : cse");
            }
            else{
                System.out.print("Highest placement : mech");
            }
        }
        else if (ece > mech){
            System.out.print("Highest placement : ece");
        }
        else if (mech > ece){
            System.out.print("Highest placement : Mech");
        }
    }
}