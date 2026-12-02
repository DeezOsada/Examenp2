# Bitácora de prompts de GitHub Copilot

Como punto de partida, estos son los prompts útiles y las correcciones aplicadas al contrastar las respuestas con la entrevista. La pareja debe ajustar este registro para que coincida con las consultas que efectivamente utilizó durante la evaluación.

1. **Prompt:** «Extrae de esta entrevista los requerimientos funcionales, las validaciones y lo que queda explícitamente fuera de alcance. Numéralos RF01, RF02…»
   **Revisión:** Se mantuvieron únicamente perros, gatos y conejos; recordatorios, peluquería, facturación electrónica y persistencia quedaron fuera de esta fase.
2. **Prompt:** «Propón un diseño Java de consola con herencia para las especies, ArrayList para pacientes, un arreglo para los turnos y un menú sencillo. Debe compilar con `javac *.java`.»
   **Revisión:** Se usó un arreglo de ocho atenciones, de 09:00 a 16:00. El límite de perro grande es estrictamente mayor que 25 kg.
3. **Prompt:** «Implementa el cálculo de consulta y vacunas: tarifas por especie, recargo solo para perros de más de 25 kg y descuento del 15% solo en la consulta para pacientes de 10 años o más. Incluye una sobrecarga para consulta sin vacunas y con vacunas.»
   **Revisión:** El descuento se aplica al precio de consulta después de calcular el recargo; las vacunas cuestan $12 cada una y no reciben descuento.
4. **Prompt:** «Implementa la atención como una operación que valide la ficha y el turno antes de ocuparlo, cobre inmediatamente y permita consultar un resumen diario.»
   **Revisión:** Una ficha inexistente no modifica la agenda. El resumen cuenta cada especie y cada vacuna aplicada, además de sumar los totales cobrados.
5. **Prompt:** «Revisa los casos de prueba de la entrevista y busca errores en los bordes: 25 kg, 25.01 kg, 10 años, turno de las 16:00, cero vacunas y tres vacunas.»
   **Revisión:** Se verificó que el turno de las 16:00 existe, que 25 kg no genera recargo y que 10 años sí activa el descuento.
6. **Prompt:** «Añade una interfaz Swing para registrar y buscar pacientes, gestionar los turnos, cobrar atenciones y consultar el resumen, reutilizando las clases existentes.»
   **Revisión:** La interfaz usa la misma lógica de `Clinica`; se conserva el menú de consola con `java Main --consola`.
7. **Prompt:** «Mejora la interfaz con pestañas, menús de navegación, una pantalla de inicio más clara y dibujos simpáticos de animales sin depender de recursos externos.»
   **Revisión:** Se añadieron pestañas para pacientes, agenda y caja, más ilustraciones vectoriales originales de perro y gato.

## Pruebas manuales recomendadas

- Firulais (ficha 1): consulta de perro grande y paciente mayor; consulta descontada de $25.50 antes de vacunas.
- Misha (ficha 2) y Tambor (ficha 3): búsqueda por «Carla Vega» debe mostrar ambas mascotas.
- Perro de 25 kg frente a perro de 25.01 kg: solo el segundo recibe el recargo.
- Paciente de 9 años frente a uno de 10 años: solo el segundo recibe el descuento en consulta.
- Intentar atender una ficha inexistente y luego ocupar el mismo turno dos veces.
- Registrar una atención con 0 y con 3 vacunas y revisar importes y resumen.
