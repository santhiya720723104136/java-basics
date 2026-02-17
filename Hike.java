import java.util.Scanner;

class Hike {
    public static void main(String[] args) {
        float performance, hike, salary, newsalary;
        Scanner in = new Scanner(System.in);
        System.out.print("Enter your performance : ");
        performance = in.nextFloat();
        System.out.print("Enter your salary : ");
        salary = in.nextFloat();

        if (performance >= 90) {
            hike = salary * 15/100;
            newsalary = salary + hike;
            System.out.print("Your new salary is :" + newsalary);
        }
        else if (performance >= 80) {
             hike = salary * 12/100;
            newsalary = salary + hike;
            System.out.print("Your new salary is :" + newsalary);
        }
        else if (performance >= 70) {
           hike = salary * 8/100;
            newsalary = salary + hike;
            System.out.print("Your new salary is :" + newsalary);
        }
        else if (performance >= 60) {
            hike = salary * 5/100;
            newsalary = salary + hike;
            System.out.print("Your new salary is :" + newsalary);

        }
        else {
            System.out.print("No hike");
        }
        }
    }
