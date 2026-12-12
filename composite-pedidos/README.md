# Patrón Composite: pedidos con cajas anidadas

## Problema y caso de uso
En mi proyecto personal (distribución de frutas y verduras) un pedido se arma con productos sueltos y con
cajas que a su vez contienen productos u otras cajas (por ejemplo, una bolsa de limones dentro de una caja
tropical). Se necesita calcular el **precio** y el **peso** de cualquier parte del pedido, sea un producto o
una caja entera, sin escribir código distinto para cada caso. Los datos y precios del ejemplo son ficticios.

## Patrón aplicado: Composite (estructural)
| Rol del patrón | Clase | Qué hace |
|---|---|---|
| Component | `ComponentePedido` (interfaz) | Define las operaciones comunes: `obtenerPrecio`, `obtenerPesoKg`, `mostrar`, `getNombre`. |
| Leaf (hoja) | `ProductoPorPeso`, `ProductoPorPieza` | Calculan su precio y peso directamente; **no tienen hijos**. |
| Composite | `Caja` | Guarda una lista de componentes (`agregar`, `quitar`) y, en cada operación, recorre a sus hijos de forma **recursiva** y suma su propio empaque y su tara. |
| Client | `Principal` | Llama a las mismas operaciones sobre una hoja o sobre un compuesto. |

## Cuándo la interfaz uniforme puede ocultar diferencias
Tratar todo igual simplifica al cliente, pero hoja y compuesto **no son iguales**:
- `agregar` y `quitar` solo tienen sentido en `Caja`. Aquí se dejaron fuera de la interfaz (diseño seguro),
  por lo que para agregar hijos el cliente necesita el tipo `Caja`. Si se pusieran en `ComponentePedido`
  (diseño transparente), una hoja tendría que lanzar error o ignorar la llamada.
- Un `obtenerPrecio()` en una hoja es una multiplicación; en una caja es un recorrido de todo el subárbol.
  Se ve igual al llamarlo, pero el costo crece con el tamaño de la estructura.
- Una caja suma además su propio empaque y su tara: el resultado no es solo la suma de los hijos.
- Si una caja pudiera contenerse a sí misma (directa o indirectamente) la recursión no terminaría; por eso
  `agregar` rechaza el caso directo, pero no detecta ciclos más largos.
- La interfaz tampoco impide mezclar cosas que no deberían ir juntas en una caja.

## Estructura de carpetas
```
composite-pedidos/
├── src/composite/
│   ├── app/Principal.java
│   ├── componente/ComponentePedido.java
│   ├── hoja/{ProductoPorPeso,ProductoPorPieza}.java
│   └── compuesto/Caja.java
├── docs/
│   ├── flujo_agentico.md
│   ├── infografia_patron.png
│   ├── salida_ejecucion.txt
│   └── uml/{diagrama_clases.svg,diagrama_secuencia.svg}
└── README.md
```

## Requisitos
- JDK 17 o superior (probado con JDK 21).

## Cómo ejecutar
Desde la raíz del repositorio:
```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -Dstdout.encoding=UTF-8 -cp out composite.app.Principal
```
En Windows (PowerShell):
```powershell
mkdir out -Force
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -Dstdout.encoding=UTF-8 -cp out composite.app.Principal
```

## Qué demuestra la ejecución
Se arma un pedido de tres niveles (pedido > caja tropical > bolsa de limones) y se ejecuta la misma
operación sobre una hoja y sobre tres compuestos: manzana $325.00; caja de verduras $198.00;
caja tropical $162.50; pedido completo $690.50 y 26.10 kg (resultados verificados con un cálculo manual).
Al quitar la caja de verduras, el total baja a $492.50 y 17.40 kg, y se muestra que una caja no puede
agregarse a sí misma. Salida completa en `docs/salida_ejecucion.txt`.
