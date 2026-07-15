Feature: Pruebas funcionales del sistema Localizame

  Scenario: Inicio de sesion exitoso con credenciales validas
    Given el usuario esta en la pagina de login de Localizame
    When ingresa el correo "admin@localizame.com" y la contrasena "Admin@12345"
    Then debe ver el dashboard del sistema

  Scenario: Inicio de sesion fallido con contrasena incorrecta
    Given el usuario esta en la pagina de login de Localizame
    When ingresa el correo "admin@localizame.com" y la contrasena "ClaveErronea123"
    Then debe ver un mensaje de error

  Scenario: Cierre de sesion exitoso
    Given el usuario ha iniciado sesion en Localizame con "admin@localizame.com" y "Admin@12345"
    When hace clic en cerrar sesion
    Then es redirigido al login

  Scenario: Login fallido con correo no registrado
    Given el usuario esta en la pagina de login de Localizame
    When ingresa el correo "noexiste@test.com" y la contrasena "Password@123"
    Then debe ver un mensaje de error

  Scenario: Verificar acceso al modulo de vehiculos
    Given el usuario ha iniciado sesion en Localizame con "admin@localizame.com" y "Admin@12345"
    When navega al modulo de vehiculos
    Then debe ver el listado de vehiculos