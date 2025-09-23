public class exercise10 {

    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0 || i % 3 == 0) {
                System.out.println("Number is divisble by 2 and 3: " + i);
            }
        }
    }
}
