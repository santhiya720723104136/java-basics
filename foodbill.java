import java.util.Scanner;
class foodbill {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the no of pizzas bought: ");
        int pizza = in.nextInt();
        System.out.print("Enter the no of puffs bought: ");
        int puffs = in.nextInt();
        System.out.print("Enter the no of drinks bought: ");
        int drinks = in.nextInt();
        System.out.print("\nBill details");
        int newpizza = pizza * 100;
        int newpuffs = puffs * 20;
        int newdrinks = drinks * 10;
        System.out.print("\n no of pizzas:" + pizza);
        System.out.print("\nNo of puffs:" + puffs);
        System.out.print("\nNo of cooldrinks:" + drinks);
        int total = newpizza + newpuffs + newdrinks;
        System.out.print("\nTotal price: " + total );

    }
}
