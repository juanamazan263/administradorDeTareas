import java.util.Scanner;
public class EjercicioJava18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double lado, area, perimetro;
        System.out.print("Ingrese uno de los lados del cuadrado para calcular su area y su perimetro: ");
        lado = sc.nextDouble();
        area = lado*lado;
        perimetro = lado*4;
        System.out.println("El area del cuadrado es: "+area);
        System.out.println("El perimetro es: "+perimetro);
    }
}
