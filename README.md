# jdbc-fonseca

Práctica de Acceso a Datos de 2.º DAM para la gestión de un catálogo de videojuegos mediante JDBC y H2.

## Entorno

- Java 21.
- Proyecto Maven.
- H2 2.5.252 en modo embebido.

## Conexión y esquema

La clase `Conexion` centraliza los parámetros de conexión con la base de datos. El paso 1.1 consulta los metadatos de JDBC y el paso 1.2 crea la tabla `videojuego`, con identificador generado por el gestor y una restricción que impide almacenar precios negativos.

## Inserción de videojuegos

El paso 2.1 reutiliza una sentencia preparada para insertar los cinco registros del catálogo. El paso 2.2 añade un sexto videojuego y recupera su identificador generado mediante JDBC.

## Consultas del catálogo

Los pasos 3.1, 3.2 y 3.3 permiten listar el catálogo, consultar por plataforma mediante parámetros y obtener un resumen agrupado de cantidades y precios medios. El método `Videojuego.desdeFila` centraliza la conversión de las filas de JDBC al modelo Java.

## Modificación y borrado

Los pasos 4.1 a 4.3 modifican un precio por identificador, aplican una rebaja del 10 % a los juegos de Switch y eliminan un registro. El número de filas afectadas permite distinguir si el videojuego existía.

## Inyección SQL y transacciones

El paso 5.1 compara una consulta construida por concatenación con una consulta parametrizada para demostrar la inyección SQL sobre el catálogo de prácticas. El paso 5.2 utiliza una transacción para insertar un conjunto de videojuegos de forma atómica, deshaciendo todas las inserciones si alguna incumple una restricción de la tabla.
