Feature: Proceso de checkout y compra en Sauce Demo
  Como usuario con productos en el carrito
  Quiero completar el proceso de checkout
  Para finalizar mi compra exitosamente

  Background:
    Given el usuario esta autenticado en la aplicacion
    And el usuario tiene productos en el carrito

  Scenario: Completar compra exitosamente con todos los datos
    When el usuario procede al checkout desde el carrito
    And el usuario completa la informacion personal:
      | firstName | lastName | postalCode |
      | Juan      | Perez    | 110111     |
    And el usuario continua al resumen de compra
    Then el usuario visualiza el resumen con los productos agregados
    And el usuario visualiza el total de la compra
    When el usuario finaliza la compra
    Then el usuario visualiza el mensaje "Thank you for your order!"
    And el usuario visualiza la confirmacion "Your order has been dispatched"

  Scenario Outline: Completar compra con diferentes usuarios
    When el usuario procede al checkout desde el carrito
    And el usuario completa la informacion personal:
      | firstName   | lastName   | postalCode   |
      | <firstName> | <lastName> | <postalCode> |
    And el usuario continua al resumen de compra
    And el usuario finaliza la compra
    Then el usuario visualiza el mensaje "Thank you for your order!"

    Examples:
      | firstName | lastName  | postalCode |
      | Maria     | Rodriguez | 500001     |
      | Carlos    | Gomez     | 760001     |

  Scenario: Verificar que no se puede continuar sin datos personales
    When el usuario procede al checkout desde el carrito
    And el usuario intenta continuar sin llenar datos
    Then el usuario visualiza el error "Error: First Name is required"
