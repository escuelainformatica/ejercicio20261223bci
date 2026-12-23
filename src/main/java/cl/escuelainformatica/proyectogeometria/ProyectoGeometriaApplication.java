package cl.escuelainformatica.proyectogeometria;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicacion ProyectoGeometria.
 *
 * <p>Inicia el servidor web embebido y la configuracion automatica de
 * Spring Boot, exponiendo la ruta {@code /formulario}.</p>
 *
 * @author Jorge Castro
 * @version 1.0
 */
@SpringBootApplication
public class ProyectoGeometriaApplication {

    /**
     * Metodo principal que arranca la aplicacion Spring Boot.
     *
     * @param args argumentos de linea de comandos (no se utilizan)
     */
    public static void main(String[] args) {
        SpringApplication.run(ProyectoGeometriaApplication.class, args);
    }
}
