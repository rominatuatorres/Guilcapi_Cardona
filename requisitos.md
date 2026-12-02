# Requisitos funcionales — Clínica Veterinaria San Roque

## Dentro del alcance

- **RF01.** Registrar pacientes de especie perro, gato o conejo. Guardar nombre del animal, especie, edad en años, peso en kilos, nombre del dueño y teléfono.
- **RF02.** Asignar automáticamente números de ficha consecutivos, comenzando en 1.
- **RF03.** Rechazar pacientes con nombre o datos del dueño vacíos, edad negativa, peso cero/negativo o peso no numérico.
- **RF04.** Cargar al iniciar los cuatro pacientes de prueba del brief: Firulais (ficha 1), Misha (2), Tambor (3) y Rocky (4), con sus datos proporcionados.
- **RF05.** Mostrar la lista completa de pacientes y buscar mascotas por nombre del dueño (coincidencia parcial, sin distinguir mayúsculas).
- **RF06.** Consultar y asignar turnos de una hora entre las 09:00 y las 16:00, ambos incluidos; permitir como máximo una atención por turno y fecha.
- **RF07.** Registrar la atención y el cobro en una sola operación, asociando paciente, fecha y turno.
- **RF08.** Cobrar la consulta según la especie: perro $25, gato $20 y conejo $18. Añadir $5 únicamente a perros que pesen más de 25 kg.
- **RF09.** Aplicar un descuento del 15% sobre el valor de la consulta para pacientes de 10 años o más. El descuento no se aplica a vacunas.
- **RF10.** Permitir de cero a tres vacunas por atención, a $12 cada una, también si el paciente no recibe vacunas.
- **RF11.** Mostrar el desglose de consulta, vacunas y total en dólares con centavos.
- **RF12.** Generar para una fecha un cierre con total recaudado, número de atenciones, cantidad de atenciones por especie y cantidad de vacunas aplicadas.
- **RF13.** Mantener los datos en memoria mientras se ejecuta la aplicación; permitir cerrar la ventana para salir.
- **RF14.** Presentar las funciones mediante una interfaz gráfica sencilla con pestañas de pacientes, agenda/cobro y cierre diario.

## Fuera de alcance

- Registrar loros, tortugas u otras especies.
- Enviar recordatorios por WhatsApp.
- Ofrecer baño o peluquería.
- Emitir facturación electrónica.
- Guardar o recuperar información después de cerrar la aplicación.
- Gestionar múltiples veterinarios, disponibilidad por profesional o más turnos que los ocho definidos.
