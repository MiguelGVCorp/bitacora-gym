# Pendientes para próximas versiones

## Hecho en la versión 2.0 (31 oct 2026)
- Entrenamiento: aviso de "sube peso", calentamiento sugerido, récords personales, semana de descarga automática (semana 8 del ciclo) y cuenta regresiva 3-2-1.
- Comida: guardar como planeado, ajustar porción, mover a otro día (hasta 7 días adelante) y escáner de código de barras con Open Food Facts.
- Progreso: cintura semanal con gráfica, fotos de progreso con comparación inicio/última, resumen de la semana compartible y recordatorios (peso, pasos, cintura y fotos, resumen y respaldo).
- Datos: copia automática semanal en Documentos/BitacoraGym del celular (se conservan las 4 más recientes).

## Hecho en la versión 2.5 (24 nov 2026)
- Temporizador: ya arranca el servicio en segundo plano (antes fallaba al leer la hora y nunca iniciaba). Muestra la cuenta regresiva en la barra de notificaciones y suena con la pantalla bloqueada.
- Comida: peso y pasos arriba, proteína destacada con sugerencia, tiempos de comida en una fila y según la hora, sin "Guardar como planeado", pregunta de madrugada ("¿fue ayer?").
- Mis alimentos: botón para guardar cada resultado; lo guardado manda sobre el cálculo de la IA.
- Progreso: resumen semanal con veredicto y gráfica de peso promedio por semana (antes estaba en Historial).

## Hecho en la versión 2.6 (30 nov 2026)
- Comida: botón **Foto** (cámara o galería). Gemini lee la etiqueta nutrimental o estima el plato; la nota con peso o piezas se usa como dato firme.
- Entrenar: si los días de la rutina llevan el día de la semana, la app sugiere el de hoy.
- Rutina de 5 días al mediodía (rev 5).

## Hecho en la versión 2.7 (1 dic 2026)
- Entrenar: selector de días en una sola fila (día de la semana + nombre corto) con título, ejercicios, series y duración aproximada.
- Comida: se quitó el campo para escribir el código de barras; botones reordenados (Foto, Escanear, Armar plato / Calcular).
- Fotos por calcular: «Guardar para después» guarda la foto con su nota y se calcula cuando haya internet.

## Hecho en la versión 2.8 (3 dic 2026)
- Entrenar: cada ejercicio puede cambiar entre kg, lb y placas tocando la etiqueta de unidad. La app recuerda la elección y cada sesión guarda con qué unidad se anotó; récords, sugerencias y metas solo comparan sesiones de la misma unidad.

## Hecho en la versión 2.9 (6 dic 2026)
- Gemini: cada intento se corta a los 35 s (ya no se queda "Calculando…"); si un modelo falla, vuelve a pedir la lista de modelos y prueba otro; la lista se refresca cada semana.
- Comida: si el texto ya trae kcal, P, C y G (una línea por alimento), se registra directo sin Gemini. Si dice "por 100 g", "por lata", etc., sí se manda a Gemini para escalar.

## Pendiente
- **Copia automática a Google Drive**: requiere crear un cliente OAuth de Google (Google Cloud Console, con la huella SHA-1 de la llave de firma) para que la app pueda iniciar sesión con Google y subir archivos. Mientras tanto: recordatorio del domingo + Exportar respaldo → Drive.

## Calendario de revisiones (desde el 26 oct 2026)
- 15 nov: revisar meta de calorías con 3 semanas de datos.
- 22 nov: actualizar el peso en el perfil.
- 21-27 dic: semana de descarga (la app la propone sola desde la semana 8).
- Mediados de enero: revisión de rutina y objetivo (se entrega como archivo de rutina).

## Hecho en la versión 2.9.2 (10 dic 2026)
- Comida: al pegar líneas con números ("Queso panela 36 g: 83 kcal, P 7, C 1, G 6"), la grasa ya no se confunde con el peso del nombre ("g: 83"). Los macros se leen solo después de las kcal.

## Hecho en la versión 2.9.3 (12 dic 2026)
- Rutina rev 8: sábado opcional (laterales, bíceps, tríceps, abdomen y caminadora inclinada). Metas de la semana 3.
- Entrenar: el sábado sugiere reponer el día que faltó en la semana; si no faltó ninguno, sugiere el sábado. El domingo sigue el orden sin caer en el sábado.
- Con 6 días, los botones de día se acomodan en 2 filas de 3.

## Hecho en la versión 2.9.4 (15 dic 2026)
- Comida: una línea con números y cantidad ("Leche … 100 g: 50 kcal, P 5.4…") guarda la cantidad; "Guardar en Mis alimentos" la guarda por 100 g o por pieza.
- Comida: si cada línea es un alimento guardado con su cantidad ("250 g de leche Lala 100 + proteína"), se calcula sin Gemini y funciona sin internet.
- Los macros de las líneas pegadas conservan un decimal.

## Hecho en la versión 2.9.5 (16 dic 2026)
- Progreso: comparador de fotos en pantalla completa. Elige fecha de antes y después, la pose (frente, lado, espalda) y el modo: lado a lado o deslizar una sobre otra.
- Tocar una foto la abre en grande; con el celular de lado, los controles van a la izquierda y las fotos ocupan toda la pantalla.
- El botón Atrás y salir de la app cierran el comparador.

## Hecho en la versión 2.9.6 (16 dic 2026)
- Comparador de fotos: ya no se sale de la pantalla con fotos grandes (las columnas y selectores se ajustan al ancho).

## Hecho en la versión 2.9.7 (21 dic 2026)
- Comida: periodo de mantenimiento programable en "Ajustar meta" (fechas o botón "Esta semana"). Esos días la meta sube a mantenimiento con la misma proteína y al terminar regresa sola al objetivo; se ve la etiqueta "Mantenimiento hasta…".
- Balance semanal y resumen: cada día se compara con la meta que tenía, y los días de mantenimiento no se mezclan con los normales (no pide recortes por esa semana).

## Hecho en la versión 2.9.8 (21 dic 2026)
- Días de mantenimiento: ahora se pueden programar varios (días sueltos como el 24 y el 31, o semanas). "Hasta" vacío = un solo día ("día libre"); se agregan y quitan como chips.
- En un día de mantenimiento la app no sugiere recortes aunque te pases, y los días siguientes no te los cobran.

## Hecho en la versión 2.9.9 (21 dic 2026)
- Días de mantenimiento remotos: `rutinas/actual.json` puede traer `"maint": [{"from","to"}]` y la app los agrega sola al perfil (se revisa en cada consulta, aunque la rutina no cambie). Si el usuario borra uno, no vuelve a aparecer. Programados: 24 y 31 dic.

## Hecho en la versión 2.10.0 (26 dic 2026)
- Días libres (sin registrar): botón "Marcar día libre" en Comida. Ese día no cuenta en el balance semanal, los promedios ni el resumen (peso y pasos sí). Se quita con "Quitar día libre".
- `rutinas/actual.json` puede traer `"free": ["AAAA-MM-DD", …]` y la app los marca sola (si el usuario lo quita, no vuelve). Marcados: 24, 25 y 31 dic.

## Hecho en la versión 2.11.0 (26 dic 2026)
- Widget "Comida de hoy" para la pantalla de inicio: kcal que te quedan (o de más), barra, y proteína con lo que falta. Marca DÍA LIBRE / MANTENIMIENTO. Se actualiza cada vez que la app guarda y se reinicia solo al cambiar de día. Tocarlo abre la app.
