public class operadorTernario {
    
    public static void main(String[] args) {
        
        int x = 1;
        int v = 2;
        
        int numeroMayor = 0;

        numeroMayor = x > v ? x : v;
        System.out.println("El numero mayor es: " + numeroMayor);

        if (x > v) {
            System.out.println("El numero mayor es: " + x);
        } else {
            System.out.println("El numero mayor es: " + v);
        }
    }
}
