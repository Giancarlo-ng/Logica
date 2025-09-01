package prueba3;


/**
 * Clase para el ejercicio nro 1.
 * 
 * @author Giancarlo nuñez
 * @version 01/09/2025
 */
public class PruebasVar3
{
    int edad;
    double altura;
    char inicialNombre;
    String nombreCompleto;
    //string estudiante ; "si","no"
    //char estudiante; "si","no"
    boolean esEstudiante; //true significa que es estudiante, false significa que no es estudiante
    
    
    /**
     * Este metodo establece el valor
     * a las propiedades del objeto
     */
    
    void setPropiedades(){ // establece el valor a las propiedades del objeto
        this.edad = 28;
        this.altura = 1.70;
        this.inicialNombre = 'G';
        this.nombreCompleto = "Giancarlo Nuñez";
        this.esEstudiante = true;    
    }
    
    void mostrarPropiedades(){
        System.out.println("Mi ficha personal:");
        //System.out.println("Edad: "+ this.edad);
        System.out.print("Edad: ");
        System.out.println(this.edad);
        System.out.print("Altura: ");
        System.out.println(this.altura);
        System.out.print("Inicial: ");
        System.out.println(this.inicialNombre);
        System.out.print("Nombre Completo: ");
        System.out.println(this.nombreCompleto);
        System.out.print("Es estudiante: ");
        System.out.println(this.esEstudiante);
    }
}
