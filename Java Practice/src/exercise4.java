import java.util.Scanner;

public class exercise4 {
    
    public static void main(String[] args) {
        
        int num = 0;

        Scanner scan = new Scanner(System.in);

        System.out.println("Introduce your number: ");
        num = scan.nextInt();
        scan.close();

        if (num %2 == 0) {
            System.out.println("Number " + num + " is divisible by 2");
        } else {
            System.out.println("Number " + num + " isn't divisible by 2");
        }

    }
}
