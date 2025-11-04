Feature: Autenticacion y acceso al catalogo de productos en Sauce Demo
  Como usuario registrado de Sauce Demo
  Quiero iniciar sesion en la aplicacion con mis credenciales
  Para acceder al catalogo de productos y realizar compras

  Scenario Outline: El usuario accede al catalogo tras autenticarse exitosamente
    Given el usuario se encuentra en la pagina de inicio de sesion de Sauce Demo
    When el usuario ingresa "<usuario>" como nombre de usuario
    And el usuario ingresa "<contrasena>" como contrasena
    And el usuario confirma el inicio de sesion
    Then el usuario visualiza el catalogo completo de productos disponibles para compra

    Examples:
      | usuario                 | contrasena   |
      | standard_user           | secret_sauce |
      | problem_user            | secret_sauce |
      | performance_glitch_user | secret_sauce |
