# Bitácora de trabajo con Copilot

Prompts representativos utilizados para orientar la solución. Las respuestas se revisaron contra la entrevista y se corrigieron antes de integrar el código.

1. **Prompt:** «Lee la entrevista de la Clínica San Roque y extrae requisitos funcionales, reglas de negocio y lo que queda fuera de alcance».
   **Corrección aplicada:** se usó el nuevo umbral de perro grande (>25 kg), no el umbral anterior de 30 kg; se dejó claro que el descuento afecta solo a la consulta.
2. **Prompt:** «Diseña clases Java sencillas con herencia y polimorfismo para pacientes perro, gato y conejo, y asigna fichas consecutivas automáticamente».
   **Corrección aplicada:** se limitó el catálogo a las tres especies registrables; el recargo por peso se implementó únicamente en `Perro`, no en una regla común para todos los animales.
3. **Prompt:** «Implementa el cálculo de consulta, vacunas y total; permite de cero a tres vacunas y aplica el descuento de paciente adulto mayor».
   **Corrección aplicada:** se verificó que el 15% se descuente solo de la consulta y que cada vacuna conserve el precio completo de $12.
4. **Prompt:** «Implementa la agenda diaria con los ocho turnos de 09:00 a 16:00, evitando duplicados, y un cierre de caja por fecha».
   **Corrección aplicada:** la ocupación se comprueba por fecha y turno; los reportes cuentan atenciones por especie y unidades de vacunas, no solo pacientes registrados.
5. **Prompt:** «Crea una interfaz gráfica Swing fácil de usar para registrar/buscar pacientes, atender y cobrar, y revisar el cierre diario».
   **Corrección aplicada:** se mantuvo el registro en memoria (sin persistencia) y se muestran errores de datos al usuario sin cerrar la aplicación. La entrevista pedía consola; se priorizó la solicitud explícita de interfaz gráfica.
