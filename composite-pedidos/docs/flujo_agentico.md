# Flujo agéntico

## Objetivo
Implementar el patrón Composite en Java sobre un caso de mi proyecto personal (pedidos con cajas anidadas)
y documentarlo con ayuda de un asistente de IA y validación humana.

## Entradas
- Caso de uso y criterios de aceptación de la actividad.
- Contexto de mi proyecto personal (distribución de frutas y verduras).
- Infografía de referencia del patrón Composite (solo como guía).

## Pasos
1. Se eligió el caso: un pedido formado por productos y cajas que contienen más productos o cajas.
2. Se definieron los roles: `ComponentePedido`, hojas `ProductoPorPeso` y `ProductoPorPieza`, compuesto `Caja`, cliente `Principal`.
3. El asistente generó el código Java en español.
4. Se compiló y ejecutó; precios y pesos se compararon con un cálculo manual (690.50 y 26.10 kg).
5. Se escribieron los diagramas de clases y de secuencia en SVG.
6. Se generó la infografía del patrón.
7. Se redactaron el README y este documento.
8. Revisión humana antes de entregar.

## Agentes y herramientas
- Claude (asistente de IA): código, SVG, infografía y documentación.
- JDK 21, Python con Pillow, Git.

## Archivos generados
- `src/composite/**.java` (5 archivos)
- `docs/uml/diagrama_clases.svg`, `docs/uml/diagrama_secuencia.svg`
- `docs/infografia_patron.png`, `docs/salida_ejecucion.txt`
- `README.md`, `docs/flujo_agentico.md`

## Validación humana
Marcar antes de entregar:
- [ ] Compilar y ejecutar en mi equipo y comparar con `salida_ejecucion.txt`.
- [ ] Abrir los SVG en el navegador y confirmar que coinciden con el código.
- [ ] Revisar la infografía y escribir el nombre del equipo.
- [ ] Poder explicar por qué la recursión funciona (una caja puede contener otra caja).
- [ ] Confirmar que el caso representa mi proyecto; los datos del ejemplo son ficticios.
