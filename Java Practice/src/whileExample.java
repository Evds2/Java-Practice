public class whileExample {
    
    public static void main(String[] args) {
        int count = 0;
        int num = 0;

        while (count <= 10) {
            System.out.println("Count value is: " + count);
            num = count++;

            System.out.println("Count x is: " + count);
        }

        System.out.println("Count is greater than 10, count value is: " + num);
    }
}
