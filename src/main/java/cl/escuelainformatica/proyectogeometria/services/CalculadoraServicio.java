package cl.escuelainformatica.proyectogeometria.services;

import cl.escuelainformatica.proyectogeometria.models.Calculadora;
import org.springframework.stereotype.Service;

/**
 * Servicio encargado de realizar los calculos geometricos (area y
 * perimetro) sobre un objeto del modelo {@link Calculadora}.
 *
 * <p>Aplica el principio de responsabilidad unica (SRP): esta clase solo
 * calcula; no muestra datos ni conoce la vista.</p>
 *
 * @author Jorge Castro
 * @version 1.0
 */
@Service
public class CalculadoraServicio {

    /**
     * Calcula el area de un rectangulo a partir de sus dimensiones.
     *
     * <p>Formula: {@code area = alto * ancho}.</p>
     *
     * @param calculadora objeto con las dimensiones del rectangulo
     * @return el area del rectangulo
     */
    public int obtenerArea(Calculadora calculadora) {
        return calculadora.getAlto() * calculadora.getAncho();
    }

    /**
     * Calcula el perimetro de un rectangulo a partir de sus dimensiones.
     *
     * <p>Formula: {@code perimetro = 2 * (alto + ancho)}.</p>
     *
     * @param calculadora objeto con las dimensiones del rectangulo
     * @return el perimetro del rectangulo
     */
    public int obtenerPerimetro(Calculadora calculadora) {
        return 2 * (calculadora.getAlto() + calculadora.getAncho());
    }
}
