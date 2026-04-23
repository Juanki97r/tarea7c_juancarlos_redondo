package servicios;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

/**
 *
 * @author Vico
 */
public class LeerJSON {

    public static void main(String[] args) throws IOException {
        // Crea un mapeador de objetos a JSON
        ObjectMapper mapeador = new ObjectMapper();
        // Permite a mapeador usar fechas según java time
        mapeador.registerModule(new JavaTimeModule());
        // Lee el catálogo de vehículos desde el fichero JSON y lo guarda en una lista de objetos de tipo Vehiculo
        ArrayList<modelos.Vehiculo> catalogo = mapeador.readValue(new File("vehiculos.json"),
                    mapeador.getTypeFactory().constructCollectionType(ArrayList.class, modelos.Vehiculo.class));
        
        // Muestra el catálogo de vehículos por consola
        System.out.println("---- Catálogo de Vehículos ----");
        catalogo.forEach(System.out::println);

        
    }
    
}