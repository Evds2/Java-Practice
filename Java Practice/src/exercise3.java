import java.util.Scanner;

public class exercise3 {
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String name;

        System.out.println("Introduce your name");
        name = scan.nextLine();
        scan.close();

        System.out.println("Hello " + name);
    }
}
