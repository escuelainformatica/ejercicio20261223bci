package cl.escuelainformatica.proyectogeometria.models;

import jakarta.validation.constraints.Positive;

/**
 * Modelo que representa un rectangulo mediante sus dimensiones
 * (alto y ancho).
 *
 * <p>Sirve como respaldo del formulario web (form backing bean) y como
 * entrada para los calculos que realiza
 * {@link cl.escuelainformatica.proyectogeometria.services.CalculadoraServicio}.</p>
 *
 * <p>Validacion de los datos (spec.md, capitulo Modelo): cada dimension
 * debe ser un numero entero (tipo {@code int}) y debe ser mayor que cero
 * (restriccion {@code @Positive}).</p>
 *
 * @author Jorge Castro
 * @version 1.0
 */
public class Calculadora {

    /** Alto del rectangulo. Debe ser un entero mayor que cero. */
    @Positive
    private int alto;

    /** Ancho del rectangulo. Debe ser un entero mayor que cero. */
    @Positive
    private int ancho;

    /**
     * Obtiene el alto del rectangulo.
     *
     * @return el alto del rectangulo
     */
    public int getAlto() {
        return alto;
    }

    /**
     * Establece el alto del rectangulo.
     *
     * @param alto el nuevo alto del rectangulo
     */
    public void setAlto(int alto) {
        this.alto = alto;
    }

    /**
     * Obtiene el ancho del rectangulo.
     *
     * @return el ancho del rectangulo
     */
    public int getAncho() {
        return ancho;
    }

    /**
     * Establece el ancho del rectangulo.
     *
     * @param ancho el nuevo ancho del rectangulo
     */
    public void setAncho(int ancho) {
        this.ancho = ancho;
    }
}
