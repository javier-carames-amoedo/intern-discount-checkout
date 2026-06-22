# Prueba técnica: Checkout con descuentos

Está permitido usar herramientas de IA, pero debes entender y poder explicar tu solución.

## Proyecto

Este repositorio contiene una pequeña aplicación Java de checkout.

Actualmente ya:

- carga productos desde `data/products.json`
- calcula totales de compra
- tiene tests para el comportamiento existente

Tu tarea es añadir descuentos por categoría.

## Configuración

Requisitos:

- Java 17
- Maven 3.9+

Antes de ejecutar la aplicación, crea el archivo de entorno local:

```bash
cp .env.example .env
```

Ejecutar tests:

```bash
mvn test
```

Ejecutar la aplicación:

```bash
mvn exec:java
```

## Tarea

Implementa descuentos por categoría cargados desde `data/discounts.json`.

Un descuento tiene esta forma:

```json
{
  "category": "books",
  "percent": 10,
  "active": true
}
```

Un descuento aplica a todos los productos cuya categoría coincida con la categoría del descuento.

## Reglas

- La comparación de categorías no debe distinguir entre mayúsculas y minúsculas.
- Ignora los descuentos inactivos.
- Ignora los descuentos inválidos:
  - categoría ausente o vacía
  - `percent <= 0`
  - `percent >= 100`
- Si varios descuentos activos y válidos coinciden con la misma categoría, aplica el porcentaje más alto.

Ejemplo:

```txt
Precio del libro: 10.00
descuento para books: 10%
precio final: 9.00
```

## Entrega

Entrega el repositorio completado, incluyendo el historial de git.

Incluye tests añadidos o actualizados para tu solución.

Añade un archivo breve `SOLUTION.md` con:

- qué has cambiado
- qué comandos has ejecutado
- suposiciones realizadas
- herramientas de IA utilizadas, si las has usado
