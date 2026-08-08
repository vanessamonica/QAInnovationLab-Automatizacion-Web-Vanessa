# language: es

Característica: Autenticación y Navegación en la Tienda

  @Test02_Navegacion
  Esquema del escenario: Navegar por categoría y subcategoría
    Dado estoy en la página de la tienda
    Y me logueo con mi usuario "<user>" y clave "<pass>"
    Cuando navego a la categoria "<categoria>" y subcategoria "<subcategoria>"
    Y agrego 2 unidades del primer producto al carrito
    Entonces valido en el popup la confirmación del producto agregado
    Y valido en el popup que el monto total sea calculado correctamente
    Cuando finalizo la compra
    Entonces valido el titulo de la pagina del carrito
    Y vuelvo a validar el calculo de precios en el carrito

    Ejemplos:
      | user              | pass         | categoria | subcategoria |
      | Vane123@gmail.com | Monic@123.12 | CLOTHES   | WOMEN        |
      | Vane123@gmail.com | incorrecta   | CLOTHES   | WOMEN        |
      | Vane123@gmail.com | Monic@123.12 | AUTOS     | WOMEN        |