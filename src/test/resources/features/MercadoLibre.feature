Feature: Product - Store

  @RegressionTest
  Scenario Outline: Validacion del precio de un producto
    Given estoy en la página de la tienda
    And me logueo con mi usuario "<usuario>" y clave "<clave>"
    When navego a la categoria "<categoria>" y subcategoria "<subcategoria>"
    And agrego <cantidad> unidades del primer producto al carrito
    Then valido en el popup la confirmación del producto agregado
    And valido en el popup que el monto total sea calculated correctamente
    When finalizo la compra
    Then valido el titulo de la pagina del carrito
    And vuelvo a validar el calculo de precios en el carrito

    Examples:
      | usuario                | clave       | categoria | subcategoria | cantidad |
      | usuario_valido@ntt.com | Clave12345  | Clothes   | Men          | 2        |
      | invalido@ntt.com       | claveErrada | Clothes   | Men          | 2        |
      | usuario_valido@ntt.com | Clave12345  | Autos     | Men          | 2        |