# onDemand

Aplicación web de ofertas de empleo. Proyecto final de Programación 2 en la Universidad El Bosque.

Las empresas publican ofertas y las personas registran su perfil (estudios, trabajos y referencias) y se postulan.

## Equipo

Es un trabajo en grupo. El repositorio original tenía 90 commits, repartidos así:

| Integrante | Commits |
|---|---|
| [juanmunoz22-bit](https://github.com/juanmunoz22-bit) | 73 |
| [dtorresl-1997](https://github.com/dtorresl-1997) | 9 |
| [fat-Ruud](https://github.com/fat-Ruud) | 6 |
| yeisonj ([JeisonJossa](https://github.com/JeisonJossa)) | 2 |

Esta copia se publica sin el historial original, porque contenía credenciales.

## Tecnologías

- Java, JSF 2.3 y PrimeFaces 8
- Hibernate 5.4 y MySQL
- Maven (empaquetado WAR)

## Estructura

- `JavaSource/co/edu/unbosque/model`: entidades
- `JavaSource/co/edu/unbosque/dao`: acceso a datos
- `JavaSource/co/edu/unbosque/logica`: lógica de negocio
- `JavaSource/co/edu/unbosque/mb`: managed beans de JSF
- `WebContent`: páginas y recursos

## Configuración

Las credenciales no están en el repositorio. Para ejecutarlo hay que definir:

1. El archivo `JavaSource/hibernate.properties`, que git ignora:

   ```properties
   hibernate.connection.password=tu_contrasena
   ```

2. Estas variables de entorno:

   | Variable | Uso |
   |---|---|
   | `DB_PASSWORD` | Contraseña de MySQL en `ConexionBD` |
   | `CORREO_USUARIO` | Cuenta que envía el correo de bienvenida |
   | `CORREO_CLAVE` | Contraseña de esa cuenta |

La URL y el usuario de la base de datos están en `JavaSource/hibernate.cfg.xml`.
