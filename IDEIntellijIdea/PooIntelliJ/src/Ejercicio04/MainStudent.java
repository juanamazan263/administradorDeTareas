package Ejercicio04;

import java.util.Scanner;

public class MainStudent {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        var student1 = new Student();
        System.out.println("Ingrese su nota final");
        student1.score= leer.nextFloat();
        student1.validacion();
    }
}
