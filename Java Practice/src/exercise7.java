import java.util.Scanner;

public class exercise7 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int hourlyWage = 15;
        int workedHours = 0;
        int salary = 0;

        System.out.println("Introduce your worked hours during this month: ");
        workedHours = scan.nextInt();
        scan.close();

        System.out.println("You've worked this month " + workedHours + " hours");
        salary = workedHours * hourlyWage;

        System.out.println("Your payment this month is for: " + salary + "$");
    }
}
