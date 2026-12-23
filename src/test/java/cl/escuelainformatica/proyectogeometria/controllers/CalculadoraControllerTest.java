package cl.escuelainformatica.proyectogeometria.controllers;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

/**
 * Pruebas de integracion del {@link CalculadoraController} usando MockMvc,
 * sin necesidad de levantar el servidor, segun el capitulo "Pruebas de
 * codigo" del spec.md.
 *
 * @author Jorge Castro
 * @version 1.0
 */
@SpringBootTest
@AutoConfigureMockMvc
class CalculadoraControllerTest {

    /** Cliente MockMvc para simular las peticiones HTTP al controlador. */
    @Autowired
    private MockMvc mockMvc;

    /**
     * Ejecuta un POST a /formulario con los parametros indicados y
     * retorna el HTML de la vista renderizada, decodificado en UTF-8.
     *
     * @param parametros parametros del formulario (nombre -> valor),
     *                   por ejemplo: Map.of("alto", "5", "ancho", "3")
     * @return el HTML de la respuesta
     * @throws Exception si la peticion falla
     */
    private String postFormulario(Map<String, String> parametros) throws Exception {
        var request = post("/formulario");
        parametros.forEach(request::param);
        MvcResult resultado = mockMvc.perform(request)
                .andExpect(status().isOk())
                .andReturn();
        return resultado.getResponse().getContentAsString(StandardCharsets.UTF_8);
    }

    /**
     * GET /formulario: responde 200 y muestra la vista formulario.html
     * con los campos Alto y Ancho.
     */
    @Test
    @DisplayName("GET /formulario muestra la vista formulario.html")
    void getFormularioMuestraVista() throws Exception {
        MvcResult resultado = mockMvc.perform(get("/formulario"))
                .andExpect(status().isOk())
                .andExpect(view().name("formulario"))
                .andReturn();
        String html = resultado.getResponse().getContentAsString(StandardCharsets.UTF_8);
        assertThat(html).contains("Alto").contains("Ancho");
    }

    /**
     * POST con alto=5, ancho=3 y boton1=area: la vista muestra el area 15.
     */
    @Test
    @DisplayName("POST con boton1=area muestra el area 15")
    void postConBotonAreaMuestraArea15() throws Exception {
        String html = postFormulario(Map.of("alto", "5", "ancho", "3", "boton1", "area"));
        assertThat(html).contains("Área calculada").contains("<span>15</span>");
    }

    /**
     * POST con alto=5, ancho=3 y boton2=permitetro: la vista muestra el
     * perimetro 16.
     */
    @Test
    @DisplayName("POST con boton2=permitetro muestra el perimetro 16")
    void postConBotonPerimetroMuestraPerimetro16() throws Exception {
        String html = postFormulario(Map.of("alto", "5", "ancho", "3", "boton2", "permitetro"));
        assertThat(html).contains("Perímetro obtenido").contains("<span>16</span>");
    }

    /**
     * POST con datos validos y sin ningun boton: la vista no muestra
     * resultados.
     */
    @Test
    @DisplayName("POST sin ningun boton no muestra resultados")
    void postSinBotonNoMuestraResultados() throws Exception {
        String html = postFormulario(Map.of("alto", "5", "ancho", "3"));
        assertThat(html).contains("<span>Sin calcular</span>").doesNotContain("<span>15</span>");
    }

    /**
     * POST con alto=-1: la vista muestra el error "El alto debe ser
     * mayor que cero" y no calcula.
     */
    @Test
    @DisplayName("POST con alto=-1 muestra el error y no calcula")
    void postConAltoNegativoMuestraError() throws Exception {
        String html = postFormulario(Map.of("alto", "-1", "ancho", "3", "boton1", "area"));
        assertThat(html)
                .contains("El alto debe ser mayor que cero")
                .contains("<span>Sin calcular</span>");
    }

    /**
     * POST con alto=abc: la vista muestra el error "El alto debe ser un
     * numero entero" y no calcula.
     */
    @Test
    @DisplayName("POST con alto=abc muestra el error y no calcula")
    void postConAltoNoNumericoMuestraError() throws Exception {
        String html = postFormulario(Map.of("alto", "abc", "ancho", "3", "boton1", "area"));
        assertThat(html)
                .contains("El alto debe ser un número entero")
                .contains("<span>Sin calcular</span>");
    }

    /**
     * POST con los campos vacios: la vista muestra los errores de ambos
     * campos.
     */
    @Test
    @DisplayName("POST con campos vacios muestra los errores de ambos campos")
    void postConCamposVaciosMuestraErroresDeAmbos() throws Exception {
        String html = postFormulario(Map.of("alto", "", "ancho", ""));
        assertThat(html)
                .contains("El alto debe ser un número entero")
                .contains("El ancho debe ser un número entero");
    }
}
