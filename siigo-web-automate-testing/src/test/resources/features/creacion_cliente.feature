#language: es

Característica: Creacion de terceros en Siigo

  @creacionCliente
  Esquema del escenario: Crear un cliente con todos los datos obligatorios.
    Dado que juan ingresa las credenciales "<usuario>", "<contrasena>" para loguearse
    Cuando el usuario hace clic en +Crear y selecciona Clientes
    Y completa el formulario de cliente con "<identificacion>", "<nombres>", "<apellidos>", "<nombreComercial>", "<ciudad>", "<direccion>", dando despues guardar
    Entonces el sistema debe redirigir al perfil del cliente creado "<validaciones>"

    Ejemplos:
      | usuario                         | contrasena               | identificacion | nombres    | apellidos | nombreComercial | ciudad | direccion         | validaciones       |
      | retoautomationsiigo@yopmail.com | T4b4ck0ff1c3P455w0rd658* | 10006          | Juan David | Coronado  | Comercial Juan  | Neiva  | Calle 2 # 47 - 32 | Perfil del tercero |