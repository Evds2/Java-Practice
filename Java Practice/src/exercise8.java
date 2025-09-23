import java.util.Scanner;

public class exercise8 {
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        double productPrice = 0;
        int iva = 21;

        System.out.println("Insert product price: ");
        productPrice = scan.nextDouble();
        scan.close();

        System.out.println("Product price is: " + productPrice);
        double priceWithIva = productPrice * iva / 100;
        productPrice = productPrice + priceWithIva;
        System.out.println("Item price is: " + productPrice + " including iva");

    }
}
