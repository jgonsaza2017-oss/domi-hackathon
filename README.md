# Domi - Sistema de Domicilios en Java

Aplicacion de consola en Java hecha para gestionar clientes, repartidores y pedidos de Domi en Bogota, eligiendo de forma automatica el repartidor que mas conviene segun distancia, tamano del pedido y clima.

## Autor
- **Johan Alexis Gonzalez Sanchez** (Trabajo individual)

## Video demo
- [Ver video aqui](https://drive.google.com/file/d/1LgatACzTDJQSxzn-kJ-fCBtI0EuDRgKv/view?usp=sharing)

## Como ejecutarlo en IntelliJ IDEA
1. Clonar el repositorio y abrir la carpeta `Domi` en IntelliJ.
2. Verificar que este seleccionado un JDK (Java 17 o superior).
3. Abrir `src/app/Main.java` y darle clic al boton verde de Run.

## Preguntas sobre colecciones y diseno
- **Por que `HashMap` para clientes y no `ArrayList`?** Porque los clientes se buscan, editan y eliminan por cedula. Con `HashMap` se encuentran directo por la llave y no deja guardar cedulas repetidas.
- **Que ventaja tiene `HashSet` para los barrios?** Evita que se repitan barrios y permite revisar rapido con `.contains()` si hay cobertura.
- **Por que `HashMap` para las distancias y que el operador no escriba los km?** Para que no haya errores al digitar la distancia y el cobro siempre sea el correcto segun el barrio.
- **Por que `ArrayList` para repartidores y pedidos?** Porque necesito recorrer todos los repartidores para cotizar y todos los pedidos para listarlos o sacar el cierre del dia. Un pedido se busca recorriendo la lista hasta encontrar su numero.
- **Como se guardan las calificaciones?** En `Repartidor` guardo dos contadores (`sumaCalificaciones` y `cantidadCalificaciones`) y con eso divido para sacar el promedio sin necesidad de crear otra lista.
- **Donde quedo la regla de la lluvia y por que?** El estado `modoLluvia` esta en `DomiService`, pero se le pasa a cada repartidor en `puedeLlevar` y `calcularCosto`. Asi cada vehiculo sabe si puede salir y aplica el 20% sin llenar el servicio de condicionales.

## Jefe final: Dron
Para agregar el dron solo toque **2 archivos**: cree `modelo/Dron.java` y agregue la opcion 4 al registrar repartidor en `app/Main.java`. No tuve que cambiar nada en `DomiService.java` porque la cotizacion usa polimorfismo con `Repartidor`.

## Reflexion de cierre
Al cerrar y abrir el programa se pierden todos los pedidos y cambios porque todo se guarda en memoria RAM. Si Domi abre otra sede con otro operador, tendriamos que guardar los datos en una base de datos centralizada para que las dos sedes vean y actualicen los mismos clientes y pedidos.

