#language: es


Característica: Iniciar sesión en la aplicación web Siigo

  @login
  Esquema del escenario: Ingresar a la pagina web de Siigo
    Dado que juan ingresa las credenciales "<usuario>", "<contrasena>" para loguearse
    Cuando valide las credenciales
    Entonces el verifica el login con el mensaje "<validacion>", "<mensaje>"

    Ejemplos:
      | usuario                         | contrasena               | validacion | mensaje                        |
      | retoautomationsiigo@yopmail.com | T4b4ck0ff1c3P455w0rd658* | exitosa    | Inicio                         |
      | Juan@yopmail.com                | T4b4ck0ff1c3P455w0rd658* | fallida    | Usuario o contraseña inválidos |