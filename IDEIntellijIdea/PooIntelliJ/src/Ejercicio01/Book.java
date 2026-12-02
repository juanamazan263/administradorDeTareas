
package Ejercicio01;
//Crea una clase book con atributos tittle y author. Crea un objeto y muestra sus datos.
public class Book {
//    Atributos
    String tittle;
    String author;

//    Constructor
    public Book(String tittle, String author) {
        this.tittle = tittle;
        this.author = author;
    }

    //    Metodos
    public void mostrarDatos(){
        System.out.println("El nombre del libro es "+tittle+" y el nombre del autror es "+author);
    }
}
