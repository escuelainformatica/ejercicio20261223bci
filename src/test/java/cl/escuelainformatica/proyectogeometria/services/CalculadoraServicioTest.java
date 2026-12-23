package cl.escuelainformatica.proyectogeometria.services;

import static org.junit.jupiter.api.Assertions.assertEquals;

import cl.escuelainformatica.proyectogeometria.models.Calculadora;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Pruebas unitarias de la clase {@link CalculadoraServicio}, segun el
 * listado del capitulo "Pruebas de codigo" del spec.md.
 *
 * @author Jorge Castro
 * @version 1.0
 */
class CalculadoraServicioTest {

    /** Servicio bajo prueba (no tiene dependencias, se instancia directo). */
    private CalculadoraServicio calculadoraServicio;

    /**
     * Prepara el servicio antes de cada prueba.
     */
    @BeforeEach
    void configurar() {
        calculadoraServicio = new CalculadoraServicio();
    }

    /**
     * Crea una calculadora con el alto y el ancho indicados.
     *
     * @param alto el alto del rectangulo
     * @param ancho el ancho del rectangulo
     * @return la calculadora configurada
     */
    private Calculadora crearCalculadora(int alto, int ancho) {
        Calculadora calculadora = new Calculadora();
        calculadora.setAlto(alto);
        calculadora.setAncho(ancho);
        return calculadora;
    }

    /**
     * Comprueba que el area de un rectangulo de 5 x 3 es 15.
     */
    @Test
    @DisplayName("obtenerArea con alto=5 y ancho=3 retorna 15")
    void obtenerAreaConDatosTipicosRetorna15() {
        assertEquals(15, calculadoraServicio.obtenerArea(crearCalculadora(5, 3)));
    }

    /**
     * Comprueba que el area de un rectangulo de 1 x 1 (minimo valor
     * valido) es 1.
     */
    @Test
    @DisplayName("obtenerArea con alto=1 y ancho=1 retorna 1")
    void obtenerAreaConMinimoValidoRetorna1() {
        assertEquals(1, calculadoraServicio.obtenerArea(crearCalculadora(1, 1)));
    }

    /**
     * Comprueba que el perimetro de un rectangulo de 5 x 3 es 16.
     */
    @Test
    @DisplayName("obtenerPerimetro con alto=5 y ancho=3 retorna 16")
    void obtenerPerimetroConDatosTipicosRetorna16() {
        assertEquals(16, calculadoraServicio.obtenerPerimetro(crearCalculadora(5, 3)));
    }

    /**
     * Comprueba que el perimetro de un rectangulo de 1 x 1 es 4.
     */
    @Test
    @DisplayName("obtenerPerimetro con alto=1 y ancho=1 retorna 4")
    void obtenerPerimetroConMinimoValidoRetorna4() {
        assertEquals(4, calculadoraServicio.obtenerPerimetro(crearCalculadora(1, 1)));
    }
}
