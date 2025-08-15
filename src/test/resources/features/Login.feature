@Login @SmokeTest
Feature: Login de usuario
  Como usuario registrado
  Quiero poder iniciar sesión en la plataforma
  Para acceder a mis funcionalidades

  # Historia de Usuario: US001 - Inicio de sesión exitoso
  Scenario: Login válido
    Given el usuario está en la página de login
    When ingresa "admin" y "admin123"
    Then se muestra la pantalla principal
    # Referencia: US001

  @WIP @Login
  # Historia de Usuario: US002 - Validación de credenciales inválidas
  Scenario Outline: Intentos de login fallidos
    Given el usuario está en la página de login
    When ingresa "<usuario>" y "<clave>"
    Then se muestra un mensaje de error de credenciales inválidas
    # Referencia: US002

    Examples:
      | usuario     | clave        |
      | admin       | claveErronea |
      | usuarioX    | 12345        |
      | pruebaUser  | passTest     |
