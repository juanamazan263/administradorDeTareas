package Ejercicio05;

public class BankAccount {
//    Atributos
    int saldoDisponible;
    int aumentar, disminuir;

//    Metodo
    public void depositar(){
        saldoDisponible=saldoDisponible+aumentar;
        System.out.println(saldoDisponible);
    }

    public void sacar(){
        saldoDisponible=saldoDisponible-disminuir;
        System.out.println(saldoDisponible);
    }
}
