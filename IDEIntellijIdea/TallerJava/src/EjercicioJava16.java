import java.util.Scanner;
public class EjercicioJava16 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double radio, area;
        System.out.println("Ingrese el radio del circulo para calcular su area (en centimetros)");
        radio = scanner.nextDouble();
        area = 3.1416*(radio*radio);
        System.out.print("El area del circulo es: "+area+"cm2");
    }
}
