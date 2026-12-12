package com.automatizacion.ejemplos;

public class Challenge {
    /***
     * Reto: El comprador selectivo en SauceDemo
     * Vas a automatizar una tienda online real de pruebas para comprar únicamente los productos que cumplan con un presupuesto específico.
     *
     * Sitio web de práctica: [https://www.saucedemo.com/](https://www.saucedemo.com/)
     *
     * Credenciales: Usuario standard_user | Contraseña secret_sauce
     *
     * Pasos que debe ejecutar tu script
     * Iniciar sesión: Abre la página, ingresa el usuario y la contraseña, y haz clic en Login.
     *
     * Capturar el inventario: Obtén una lista con todos los contenedores de productos visibles en la página (hay 6 en total).
     *
     * Recorrer los productos (for): Usa un bucle for para iterar sobre cada producto de la lista.
     *
     * Evaluar el precio (if): Dentro del bucle, extrae el nombre y el precio de cada producto:
     *
     * Si el precio es menor a $20.00: Haz clic en su botón "Add to cart" e imprime en consola: Agregado: [Nombre] - $[Precio].
     *
     * Si el precio es mayor o igual a $20.00: No lo agregues e imprime en consola: Descartado por presupuesto: [Nombre].
     *
     * Resumen final: Al terminar el bucle, imprime cuántos productos se agregaron en total al carrito.
     *
     * Pistas técnicas
     * Lista de elementos: Usa find_elements (en plural) buscando por la clase inventory_item para obtener la lista sobre la cual harás el for.
     *
     * Limpieza de texto: El precio en la web viene como texto con el símbolo de dólar (ej. "$15.99"). Antes de compararlo en tu if, quita el símbolo $ con .replace("$", "") y conviértelo a número decimal (float en Python o Double.parseDouble() en Java).
     *
     * Búsqueda relativa: Dentro del for, busca el nombre, el precio y el botón dentro de la variable del producto actual (por ejemplo, producto.find_element(...)), no desde el driver completo.
     *
     * Reto extra (Opcional)
     * Al final del script, captura el número rojo que aparece sobre el ícono del carrito de compras y usa un if (o un assert) para verificar que coincide con la cantidad de productos que contó tu bucle.
     */
}
