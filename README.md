# Ejercicio Calculadora de Consumo Energético (Spring Boot MVC)
Desarrolla una aplicación web sin base de datos utilizando Spring Boot MVC y Thymeleaf que permita calcular el consumo eléctrico estimado y el costo mensual de un equipo o electrodoméstico.

Puede usar de ejemplo [spec.md](spec.md)


## Arquitectura y Modelado
Implementa un modelo de entrada con validaciones declarativas para: nombre del equipo (obligatorio), potencia en Watts (mayor a 0), horas de uso diario (mínimo 0.1) y costo por kWh (mayor a 0).

Define un modelo o estructura de salida que contenga: nombre del equipo, consumo diario en kWh, consumo mensual en kWh (proyección a 30 días), costo mensual estimado y clasificación del nivel de consumo (BAJO, MODERADO o ALTO), redondeando los valores numéricos a dos decimales.

* String nombreEquipo
* double kwhDiario
* double kwhMensual
* double costoMensual
* String nivelConsumo

## Lógica de Negocio (Servicio)
Crea un componente de servicio que calcule el consumo diario, mensual y el costo total.

Valida en el dominio que la entrada no sea nula y que los parámetros numéricos sean estrictamente mayores a cero (lanzando excepción si no se cumple).

Clasifica el consumo mensual según rangos definidos (por ejemplo: menor a 30 kWh como BAJO, entre 30 y 100 kWh como MODERADO, y mayor a 100 kWh como ALTO).

## Controlador y Vista MVC
Expón una ruta GET / que inicialice el formulario vacío y renderice la vista principal.

Expón una ruta POST /calcular que reciba y valide los datos del formulario; si hay errores de validación, debe volver a la vista mostrando los mensajes correspondientes sin ejecutar el cálculo. Si son válidos, debe invocar al servicio y pasar el resultado al modelo para su visualización.

Diseña la plantilla HTML con formulario, mensajes de error por campo y un bloque condicional para mostrar el resumen calculado.

## Pruebas Unitarias
Verifica la lógica del servicio de forma aislada (sin contexto de Spring).

Cubre al menos los tres niveles de consumo mediante casos parametrizados y comprueba el lanzamiento de excepción ante entradas inválidas.

## Pruebas de Integración
Prueba la capa web MVC (@WebMvcTest / MockMvc) verificando códigos HTTP, nombres de vista, presencia/ausencia de atributos en el modelo y comportamiento ante datos válidos e inválidos.

## Pruebas End-to-End (E2E)
Levanta la aplicación en un puerto real de prueba y valida el flujo completo desde la carga inicial del formulario (GET /) hasta el envío de datos (POST /calcular) y la verificación del HTML final renderizado.

## Cobertura de Código
Configura JaCoCo en el ciclo de construcción para generar el reporte HTML de cobertura y establecer una regla mínima exigida (por ejemplo, 80 % de cobertura de líneas), asegurando que mvn clean verify ejecute todas las pruebas y valide el umbral.

