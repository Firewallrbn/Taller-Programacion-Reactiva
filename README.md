# Taller de Operadores de Programación Reactiva

Este proyecto implementa un taller práctico sobre operadores de programación reactiva utilizando **RxJava** y **Reactor Core**. El objetivo es aprender a transformar, filtrar y combinar flujos de datos de manera reactiva mediante ejemplos prácticos y un caso de uso real.

## Pre-requisitos

- **Java 17** o superior
- **Maven** instalado y configurado
- Conocimientos básicos de Java
- Familiaridad con conceptos de programación reactiva

## Estructura del Proyecto

```
src/main/java/
├── MapOperatorExample.java          # RxJava - map
├── FilterOperatorExample.java       # RxJava - filter
├── FlatMapOperatorExample.java      # RxJava - flatMap
├── MergeOperatorExample.java        # RxJava - merge
├── ZipOperatorExample.java          # RxJava - zip
└── reactor/
    ├── MapOperatorExample.java      # Reactor - map
    ├── FilterOperatorExample.java   # Reactor - filter
    ├── FlatMapOperatorExample.java  # Reactor - flatMap
    ├── MergeOperatorExample.java    # Reactor - merge
    ├── ZipOperatorExample.java      # Reactor - zip
    └── CustomExample.java           # Caso real: Tienda Online
```

## Operadores Cubiertos

| Operador | Descripción |
|----------|-------------|
| **map** | Transforma cada elemento emitido aplicando una función. Se usa para modificar datos (ej: multiplicar valores, convertir tipos). |
| **filter** | Filtra los elementos según una condición booleana. Solo pasan los elementos que cumplen la condición. |
| **flatMap** | Transforma cada elemento en un nuevo Publisher/Observable y aplana todos los resultados en una única secuencia. Ideal para operaciones asíncronas por cada elemento. |
| **merge** | Combina múltiples flujos en uno solo, emitiendo los elementos en el orden en que se producen. Útil para unir fuentes de datos paralelas. |
| **zip** | Combina elementos de múltiples flujos en pares, sincronizando las emisiones. Espera a que cada flujo emita su siguiente elemento antes de combinarlos. |

## Cómo Ejecutar los Ejemplos

### Compilar el proyecto

```bash
mvn compile
```

### Ejemplos de RxJava (paquete raíz)

```bash
mvn -q exec:java -Dexec.mainClass=MapOperatorExample
mvn -q exec:java -Dexec.mainClass=FilterOperatorExample
mvn -q exec:java -Dexec.mainClass=FlatMapOperatorExample
mvn -q exec:java -Dexec.mainClass=MergeOperatorExample
mvn -q exec:java -Dexec.mainClass=ZipOperatorExample
```

### Ejemplos de Reactor (paquete reactor)

```bash
mvn -q exec:java -Dexec.mainClass=reactor.MapOperatorExample
mvn -q exec:java -Dexec.mainClass=reactor.FilterOperatorExample
mvn -q exec:java -Dexec.mainClass=reactor.FlatMapOperatorExample
mvn -q exec:java -Dexec.mainClass=reactor.MergeOperatorExample
mvn -q exec:java -Dexec.mainClass=reactor.ZipOperatorExample
```

### Caso Real - Tienda Online

```bash
mvn -q exec:java -Dexec.mainClass=reactor.CustomExample
```

## Paso 4 - Caso Real: Procesamiento de Pedidos

### Escenario

Se simula una tienda online que recibe pedidos de dos fuentes (tienda física y tienda en línea). El sistema debe:

1. **Combinar** pedidos de ambas fuentes usando `merge`
2. **Validar** y filtrar pedidos inválidos (cantidad ≤ 0) usando `filter`
3. **Aplicar descuentos** por categoría (Electronics 10%, Clothing 5%) usando `flatMap`
4. **Calcular totales** por pedido usando `map`
5. **Sumar ventas totales** usando `reduce`
6. **Identificar categorías únicas** usando `distinct`
7. **Combinar métricas** (total ventas + cantidad pedidos) usando `zip`
8. **Simular tiempo real** con `delayElements`

### Resultado esperado

- 8 pedidos válidos procesados (2 inválidos filtrados)
- Total de ventas: $4,076.00
- Categorías procesadas: Electronics y Clothing
- Simulación de pedidos en tiempo real con delay de 500ms

## RxJava vs Reactor - Diferencias Clave

| Aspecto | RxJava | Reactor |
|---------|--------|---------|
| Clase principal | `Observable` | `Flux` |
| Valor único | `Single` | `Mono` |
| Combinar flujos | `Observable.merge()` | `Flux.merge()` |
| Combinar en pares | `Observable.zip()` | `Flux.zip()` |
| Ecosistema | Netflix, Android | Spring WebFlux, Project Reactor |

Ambas librerías implementan el estándar **Reactive Streams** y los operadores tienen la misma lógica. La elección depende del ecosistema que uses: Reactor es nativo de Spring, mientras que RxJava es más común en Android y aplicaciones standalone.

## Resumen y Conclusión

En este taller aprendimos:

- **5 operadores fundamentales** de programación reactiva: `map`, `filter`, `flatMap`, `merge` y `zip`
- Cómo implementar cada operador tanto en **RxJava** como en **Reactor**
- Cómo combinar múltiples operadores para resolver un **caso de uso real** (procesamiento de pedidos)
- Las diferencias y similitudes entre las dos librerías más populares de programación reactiva en Java

La programación reactiva permite manejar flujos de datos asíncronos y event-driven de forma elegante y eficiente. Los operadores vistos en este taller son la base para construir aplicaciones reactivas más complejas y robustas.

## Configuración del Proyecto

El archivo `pom.xml` incluye las siguientes dependencias:

- **RxJava 2.2.21** - Librería reactiva de Netflix
- **Reactor Core 3.4.11** - Librería reactiva de Pivotal (base de Spring WebFlux)
- **Java 17** - Versión del compilador
