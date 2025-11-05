Feature: Gestión del carrito de compras en Sauce Demo
  Como usuario autenticado
  Quiero agregar productos al carrito
  Para preparar mi compra

  Background:
    Given el usuario esta autenticado en la aplicacion

  Scenario: Agregar un producto al carrito exitosamente
    When el usuario agrega "Sauce Labs Backpack" al carrito
    Then el carrito muestra 1 producto
    And el producto "Sauce Labs Backpack" aparece en el carrito

  Scenario: Agregar multiples productos al carrito
    When el usuario agrega "Sauce Labs Backpack" al carrito
    And el usuario agrega "Sauce Labs Bike Light" al carrito
    Then el carrito muestra 2 productos
    And el producto "Sauce Labs Backpack" aparece en el carrito
    And el producto "Sauce Labs Bike Light" aparece en el carrito
