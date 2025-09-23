import java.util.Scanner;

public class exercise11 {
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int sales;
        int profitSales = 0;

        System.out.println("Introduce number of sales:");
        sales = scan.nextInt();
        System.out.println("Number of sales is: " + sales);

        for (int i = 1; i <= sales; i++) {
            System.out.println("Enter amount of sales no #" + i);
            int amount = scan.nextInt();
            profitSales = profitSales + amount;
        }

        System.out.println("Total sales are for: " + profitSales); 
        scan.close();
    }
}
