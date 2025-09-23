import java.util.Scanner;

public class exercise12 {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int num;

        do {
            System.out.println("Introduce a number higher than 0");
            num = scan.nextInt();
        } while (num <= 0);

        System.out.println("Number introduced was: " + num);
        scan.close();
    }
}
