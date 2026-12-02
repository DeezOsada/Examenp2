# Requerimientos funcionales — Clínica Veterinaria San Roque

## Dentro del alcance

- **RF01.** Registrar pacientes de especie perro, gato o conejo con nombre, edad en años, peso en kilos, nombre del dueño y teléfono.
- **RF02.** Asignar automáticamente números de ficha consecutivos, comenzando en 1. Al iniciar, cargar las fichas de Firulais (perro, 12 años, 30 kg, Andrés Mora, 0991234567), Misha (gata, 3 años, 4.5 kg, Carla Vega, 0987654321), Tambor (conejo, 2 años, 1.8 kg, Carla Vega, 0987654321) y Rocky (perro, 4 años, 12 kg, Pedro Ruiz, 0975551234).
- **RF03.** Rechazar edades negativas, pesos menores o iguales a cero y datos de texto vacíos; mantener el programa funcionando después de entradas incorrectas.
- **RF04.** Mostrar la lista completa de pacientes y buscar todas las mascotas por el nombre del dueño.
- **RF05.** Mostrar los ocho turnos fijos de una hora, de 09:00 a 16:00 inclusive, que se repiten cada día; permitir un solo paciente por turno.
- **RF06.** En una operación, identificar al paciente por su número de ficha, asignarle un turno disponible, registrar la atención y cobrarla. Si el paciente no existe o el turno no está libre, informar el problema sin cerrar el programa.
- **RF07.** Cobrar la consulta según la especie: perro $25, gato $20 y conejo $18. Para perros de más de 25 kg, sumar $5. No aplicar ese recargo a gatos ni conejos.
- **RF08.** Permitir de cero a tres vacunas por atención, a $12 cada una, independientemente de la especie.
- **RF09.** Aplicar un descuento del 15% a la consulta de pacientes de 10 años o más; no descontar las vacunas.
- **RF10.** Mostrar por atención el valor de la consulta, el de las vacunas y el total, con dos decimales.
- **RF11.** Mostrar el resumen del día: recaudación total, cantidad de atenciones por especie y cantidad de vacunas aplicadas.
- **RF12.** Presentar un menú numérico que se repita hasta que la persona elija salir.
- **RF13.** (Ampliación solicitada) Ofrecer una interfaz gráfica con pestañas para pacientes, agenda, atención/cobro y resumen, con formularios y mensajes dentro de la ventana principal.

## Fuera de alcance

- Registrar loros, tortugas u otras especies.
- Enviar recordatorios por WhatsApp.
- Ofrecer baño o peluquería.
- Emitir facturación electrónica.
- Guardar pacientes, citas o cobros al cerrar el programa; los datos se mantienen solo durante la ejecución.
- Manejar fechas o más de una jornada: la agenda de esta versión contiene los mismos ocho turnos del día.

## Revisión

Los RF01–RF12 reflejan las necesidades de la entrevista y sus límites. RF13 no proviene de la entrevista original: se añadió después, a petición del usuario, como requisito de interfaz. RF03 incluye validaciones defensivas para campos vacíos, además de las validaciones explícitas de edad y peso que indicó la clienta.

## Ejecución

Desde la carpeta `src`, compilar con `javac *.java` y ejecutar `java Main` para abrir la interfaz gráfica. Para usar el menú de consola, ejecutar `java Main --consola`.
