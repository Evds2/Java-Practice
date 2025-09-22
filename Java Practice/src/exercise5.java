import java.util.Scanner;

public class exercise5 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = 0;
        int sum = 0;

        System.out.println("Introduce your number: ");
        do {
            num = scan.nextInt();
            scan.close();

            if (num <= 1) {
                System.out.println("Number introduced has to be higher than 1");
            }
        } while (num <= 1);

        for (int i = 1; i <= num; i++) {
            sum = sum + i;
        }
        System.out.println("Result is: " + sum);

    }
}
