# CarritoDeCompras

## Descripción

Este proyecto implementa un sistema sencillo de **carrito de compras en Java**, aplicando principios de **refactorización y buenas prácticas de programación orientada a objetos**.

El objetivo del ejercicio es mejorar un código inicial aplicando conceptos como separación de responsabilidades, encapsulación, manejo de excepciones y mejora de la escalabilidad del sistema.

---

## Características principales

* Separación de responsabilidades entre clases.
* Encapsulación mediante **getters y setters**.
* Validación de datos en los constructores y setters.
* Manejo de **excepciones** para evitar errores en tiempo de ejecución.
* Uso de **constantes** para evitar valores primitivos repetidos.
* Sobreescritura del método `toString()` para mejorar la impresión de objetos.
* Uso de una estructura **HashMap** para mejorar la escalabilidad del carrito.
* Posibilidad de manejar **cantidades de cada producto** dentro del carrito.

---

## Estructura del proyecto

El proyecto está compuesto por las siguientes clases:

### Item.java

Representa un producto que puede ser añadido al carrito de compras.
Incluye el nombre del producto y su precio, con validación para evitar valores inválidos.

### CarritoDeCompras.java

Gestiona los productos añadidos al carrito.
Permite:

* Agregar productos
* Eliminar productos
* Listar los productos del carrito
* Calcular el total de la compra
* Imprimir el detalle del carrito

### Main.java

Clase principal del programa que permite probar el funcionamiento del carrito de compras.

---

## Ejemplo de funcionamiento

Salida del programa:

```
Detalles del carrito de compras:
Camiseta - €20.99 | Cantidad: 2
Pantalones - €34.99 | Cantidad: 1
Total: €76.97
```

---

## Compilación y ejecución

Para compilar el proyecto desde la terminal:

```
javac *.java
```

Para ejecutar el programa:

```
java Main
```

---

## Autor

Proyecto realizado como ejercicio de refactorización en Java.

Alumno: Cristian Hidalgo Ramos
Repositorio: CarritoDeCompras
