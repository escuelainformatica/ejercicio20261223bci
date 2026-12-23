# Descripcion

Un proyecto que calcule el area y perimetro de un rectangulo.

Nota: No use o lea las imagenes de este documento. Son solo para guia visual y no debe ocuparse para referencia.

## Principios de programación
* SRP Single Responsibility Principle
* DRY Don't repeat yourself.
* KISS Keep it simple stupid.
* OOP Object-oriented programming
* Comenta todas las funciones y clases. Utiliza Javadoc para documentar.

## Datos del proyecto

* Nombre: ProyectoGeometria
* Grupo: cl.escuelainformatica
* Paquete: cl.escuelainformatica.proyectogeometria
* Version: 1.0
* Autor: Jorge Castro

## Tecnologias

* JAVA 17  (Ya esta instalado, no es necesario validar)
* Maven 30.10.0 (Ya esta instalado, no es necesario validar)
* Spring boot 4.2.1
    * Java
    * Maven
    * Jar
* Spring Web
* Thymeleaf
* JUnit 5 para las pruebas unitarias
* MockMvc para las pruebas de integracion (si fuera necesario)
* Playwright para las pruebas E2E
* JaCoCo para la cobertura de codigo

## Modelo
Use la carpeta /models

* Calculadora
  * Alto
    * tipo: entero
    * validacion: debe ser un número entero, y debe ser mayor que cero.
  * Ancho: entero
    * tipo: entero
    * validacion: debe ser un número entero, y debe ser mayor que cero.

## Servicio
Use la carpeta /services

* CalculadoraServicio
  * Funcion llamada obtenerArea que recibe un objeto del tipo Calculadora -> el area de ese objeto (entero)
  * Funcion llamada obtenerPerimetro que recibe un objeto del tipo Calculadora -> el perimetro de ese objeto (entero)


## Controlador
Use la carpeta /controllers

* CalculadoraController
  * Una accion llamada formulario
    * La ruta para llamara va a ser /formulario [get] [post]
    * La funcion: va a mostrar un vista formulario.html
    * En esta accion se va a mostrar un formulario y va a realizar el calculo respectivo usando la clase de servicio CalculadoraServicio

## Vista
* Formulario.html
  * Un formulario web con dos cuadros de texto para ingresar los datos del modelo Calculadora
  * Dos botones
    * un boton con el nombre boton1 y valor area, para obtener el area
    * otro boton con el nombre boton2 y valor permitetro para obtener el perimetro
  * Dos etiquetas, una para mostrar el area calculada y otra etiqueta para mostrar el perimetro obtenido

![alt text](image.png)

## Pruebas de codigo

### Pruebas unitarias
Usar JUnit 5. Ubicarlas en src/test/java, en el mismo paquete que la clase probada.

* CalculadoraServicio.obtenerArea: con alto=5 y ancho=3 retorna 15.
* CalculadoraServicio.obtenerArea: con alto=1 y ancho=1 retorna 1 (minimo valor valido).
* CalculadoraServicio.obtenerPerimetro: con alto=5 y ancho=3 retorna 16.
* CalculadoraServicio.obtenerPerimetro: con alto=1 y ancho=1 retorna 4.
* Calculadora (validacion): con alto=-1 la validacion falla.
* Calculadora (validacion): con ancho=0 la validacion falla.

### Pruebas de integracion
Usar MockMvc. Probar CalculadoraController sin necesidad de levantar el servidor.

* GET /formulario: responde 200 y muestra la vista formulario.html con los campos Alto y Ancho.
* POST /formulario con alto=5, ancho=3 y boton1=area: la vista muestra el area 15.
* POST /formulario con alto=5, ancho=3 y boton2=permitetro: la vista muestra el perimetro 16.
* POST /formulario con datos validos y sin ningun boton: la vista no muestra resultados.
* POST /formulario con alto=-1: la vista muestra el error "El alto debe ser mayor que cero" y no calcula.
* POST /formulario con alto=abc: la vista muestra el error "El alto debe ser un número entero" y no calcula.
* POST /formulario con los campos vacios: la vista muestra los errores de ambos campos.

### Pruebas E2E
Usar Playwright (proyecto Node.js aparte, por ejemplo en la carpeta /e2e). Requiere la aplicacion corriendo en http://localhost:8080.

* Abrir /formulario: se ven los campos Alto y Ancho y los dos botones.
* Ingresar alto=5 y ancho=3 y presionar el boton de area: la etiqueta muestra 15.
* Ingresar alto=5 y ancho=3 y presionar el boton de perimetro: la etiqueta muestra 16.
* Ingresar alto=-1 y enviar el formulario: se muestra el mensaje de error y ningun resultado.
* Ingresar alto=abc y enviar el formulario: se muestra el mensaje de error y ningun resultado.

### Cobertura de codigo
Genere tambien (usando JaCoCo) la cobertura de codigo.
