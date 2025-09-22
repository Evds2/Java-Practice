import java.util.Scanner;

public class exercise6 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num;

        System.out.println("Introduce a number to scan");
        num = scan.nextInt();
        scan.close();

        char value = (char) num;

        System.out.println("The ASCII character for " + num + " is: " + value);

    }
}
