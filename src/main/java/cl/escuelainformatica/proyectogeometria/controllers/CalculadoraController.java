package cl.escuelainformatica.proyectogeometria.controllers;

import cl.escuelainformatica.proyectogeometria.models.Calculadora;
import cl.escuelainformatica.proyectogeometria.services.CalculadoraServicio;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Controlador web que gestiona el formulario de calculo de un rectangulo.
 *
 * <p>Atiende la ruta {@code /formulario} en dos modos: con GET muestra el
 * formulario vacio por primera vez; con POST recibe los datos ingresados,
 * los valida (numeros enteros mayores que cero), realiza el calculo
 * solicitado (area o perimetro) delegando en {@link CalculadoraServicio}
 * y vuelve a mostrar la vista {@code formulario.html} con los datos y el
 * resultado, o con los mensajes de error si la validacion falla.</p>
 *
 * @author Jorge Castro
 * @version 1.0
 */
@Controller
public class CalculadoraController {

    /** Nombre de la vista (plantilla Thymeleaf) del formulario. */
    private static final String VISTA_FORMULARIO = "formulario";

    /** Servicio con la logica de calculo (inyectado por constructor). */
    private final CalculadoraServicio calculadoraServicio;

    /**
     * Constructor que inyecta el servicio de calculo.
     *
     * @param calculadoraServicio servicio que calcula area y perimetro
     */
    public CalculadoraController(CalculadoraServicio calculadoraServicio) {
        this.calculadoraServicio = calculadoraServicio;
    }

    /**
     * Muestra el formulario vacio por primera vez.
     *
     * <p>Agrega al modelo un objeto {@link Calculadora} nuevo para el
     * binding del formulario con Thymeleaf.</p>
     *
     * @param model modelo de la vista
     * @return el nombre de la vista {@code formulario}
     */
    @GetMapping("/formulario")
    public String formulario(Model model) {
        model.addAttribute("calculadora", new Calculadora());
        return VISTA_FORMULARIO;
    }

    /**
     * Procesa el formulario y realiza el calculo respectivo.
     *
     * <p>Primero valida los datos ingresados: el alto y el ancho deben ser
     * numeros enteros mayores que cero. Si la validacion falla, vuelve a
     * mostrar la vista con los mensajes de error, sin realizar calculos.</p>
     *
     * <p>Si los datos son validos, segun el boton presionado: si se presiono
     * {@code boton1} (valor {@code area}) calcula el area; si se presiono
     * {@code boton2} (valor {@code permitetro}) calcula el perimetro. En
     * ambos casos vuelve a mostrar la vista con los datos ingresados y el
     * resultado obtenido.</p>
     *
     * @param calculadora objeto con el alto y el ancho ingresados
     * @param resultado resultado del binding y la validacion de los datos
     * @param boton1 valor del boton de area o {@code null} si no se presiono
     * @param boton2 valor del boton de perimetro o {@code null} si no se presiono
     * @param model modelo de la vista
     * @return el nombre de la vista {@code formulario}
     */
    @PostMapping("/formulario")
    public String formulario(@Valid @ModelAttribute("calculadora") Calculadora calculadora,
                             BindingResult resultado,
                             @RequestParam(name = "boton1", required = false) String boton1,
                             @RequestParam(name = "boton2", required = false) String boton2,
                             Model model) {
        if (resultado.hasErrors()) {
            return VISTA_FORMULARIO;
        }
        if ("area".equals(boton1)) {
            model.addAttribute("area", calculadoraServicio.obtenerArea(calculadora));
        }
        if ("permitetro".equals(boton2)) {
            model.addAttribute("perimetro", calculadoraServicio.obtenerPerimetro(calculadora));
        }
        return VISTA_FORMULARIO;
    }
}
