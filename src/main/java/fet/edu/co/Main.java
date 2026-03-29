package fet.edu.co;

public class Main {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria(1000);

        Cajero cajero1 = new Cajero(cuenta, 500);
        Cajero cajero2 = new Cajero(cuenta, 500);
        Cajero cajero3 = new Cajero(cuenta, 500);
        Cajero cajero4 = new Cajero(cuenta, 500);

        Thread t1 = new Thread(cajero1, "Cajero 1");
        Thread t2 = new Thread(cajero2, "Cajero 2");
        Thread t3 = new Thread(cajero3, "Cajero 3");
        Thread t4 = new Thread(cajero4, "Cajero 4");

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Saldo final en la cuenta: " + cuenta.getSaldo());
    }
}