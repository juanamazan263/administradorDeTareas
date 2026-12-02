package Ejercicio04;
//Crea una clase Student con atributo score y un metodo que diga si aprobó (mayor o igual a 60)
public class Student {
//    Atributos
    float score;

//    Metodos
    public void validacion(){
        if (score >= 6.0) {
            System.out.println("Usted aprovó");
        }else {
            System.out.println("Usted reprobó");
        }
    }
}
