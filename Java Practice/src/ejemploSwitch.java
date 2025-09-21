public class ejemploSwitch {

    public static void main(String[] args) {

        System.out.println("Ejecucion bloque 1");

        int num = 3;

        switch (num) {
            case 1:
                System.out.println("Ejecucion bloque valor 1");
                break;

            case 2:
                System.out.println("Ejecucion bloque valor 2");
                break;

            case 3:
                System.out.println("Ejecucion bloque valor 3");
                break;

            default:
                System.out.println("Ejecucion bloque default");
                break;
        }

        System.out.println("Ejecucion bloque 2");

        if (num == 1) {
            System.out.println("Ejecucion bloque valor 1");
        } else if (num == 2) {
            System.out.println("Ejecucion bloque valor 2");
        } else if (num == 3) {
           System.out.println("Ejecucion bloque valor 3");
        } else {
            System.out.println("Ejecucion bloque valor 4");
        }
    }
}
