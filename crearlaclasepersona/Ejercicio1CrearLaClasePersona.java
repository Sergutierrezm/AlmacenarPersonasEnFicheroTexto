
package ejercicio1.crearlaclasepersona;

/**
 *
 * @author sergiogutierrez
 */
public class Ejercicio1CrearLaClasePersona {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // Persona con constructor vacio
        
        persona persona1 = new persona();
        persona1.setNombre("Sergio");
        persona1.setApellido("Garcia");
        persona1.setCiudad("Madrid");
        persona1.setNacionalidad("Spain");
        persona1.setEdad(28);
        
        
        
         //Persona con constructor solo nombre
    
        persona persona2 = new persona("Adrian");
        persona2.setApellido("Perez");
        persona2.setCiudad("Barcelona");
        persona2.setNacionalidad("Spain");
        persona2.setEdad(26);
        
        
        
        //Persona con constructor todos los atributos
        
        
        persona persona3 = new persona("Javier", "Galan", "Sevilla", "Spain", 28);
        
        //Mostrar la informacion de todas las personas
        
        System.out.println("Informacion de todas las personas");
        System.out.println("--------------");
        persona1.mostrarInformacion();
        persona2.mostrarInformacion();
        persona3.mostrarInformacion();
        
        
        
        
    }
    
    
        
        
        
    
}
