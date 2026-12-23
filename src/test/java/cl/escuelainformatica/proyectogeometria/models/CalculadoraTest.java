package cl.escuelainformatica.proyectogeometria.models;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Pruebas unitarias de la validacion del modelo {@link Calculadora},
 * segun el capitulo "Modelo" del spec.md: alto y ancho deben ser enteros
 * mayores que cero.
 *
 * @author Jorge Castro
 * @version 1.0
 */
class CalculadoraTest {

    /** Validador de Bean Validation para comprobar las restricciones. */
    private final Validator validador = Validation.buildDefaultValidatorFactory().getValidator();

    /**
     * Comprueba que un alto negativo no pasa la validacion.
     */
    @Test
    @DisplayName("validacion: con alto=-1 la validacion falla")
    void validacionFallaConAltoNegativo() {
        Calculadora calculadora = new Calculadora();
        calculadora.setAlto(-1);
        calculadora.setAncho(3);

        Set<ConstraintViolation<Calculadora>> violaciones = validador.validate(calculadora);

        assertFalse(violaciones.isEmpty());
        assertEquals(1, violaciones.size());
        assertEquals("alto", violaciones.iterator().next().getPropertyPath().toString());
    }

    /**
     * Comprueba que un ancho igual a cero no pasa la validacion.
     */
    @Test
    @DisplayName("validacion: con ancho=0 la validacion falla")
    void validacionFallaConAnchoCero() {
        Calculadora calculadora = new Calculadora();
        calculadora.setAlto(3);
        calculadora.setAncho(0);

        Set<ConstraintViolation<Calculadora>> violaciones = validador.validate(calculadora);

        assertFalse(violaciones.isEmpty());
        assertEquals(1, violaciones.size());
        assertEquals("ancho", violaciones.iterator().next().getPropertyPath().toString());
    }
}
