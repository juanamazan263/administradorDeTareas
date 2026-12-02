
package ClasesYObjetos;


public class Coche {
    //Atributos
    String color;
    String marca;
    int km;
    
    //Metodo
    public static void main(String[] args) {
        Coche coche1 = new Coche ();
        
        coche1.color = "Blanco";
        coche1.marca="Audi";
        coche1.km=0;
        
        System.out.println("el color del coche1 es: "+coche1.color);
        System.out.println("la marca del coche1 es: "+coche1.marca);
        System.out.println("el kilometraje del coche1 es: "+coche1.km);
        
        Coche coche2 = new Coche();
        
        coche2.color = "rojo";
        coche2.marca = "ferrari";
        coche2.km = 100;
        
        System.out.println("el color del coche2 es: "+coche2.color);
        System.out.println("la marca del coche2 es: "+coche2.marca);
        System.out.println("el kilometraje del coche2 es: "+coche2.km);
        
    }
}
