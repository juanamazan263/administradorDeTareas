package Ejercicio05;

public class MainBank {
    public static void main(String[] args) {
        var persona1 = new BankAccount();
        persona1.saldoDisponible=200000;
        persona1.aumentar=10000;
        persona1.depositar();
        persona1.disminuir=5000;
        persona1.sacar();
    }
}
