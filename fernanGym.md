# FernanGym 🏋️

## 1. Descripción del proyecto

**FernanGym** es una aplicación desarrollada en Java que simula el funcionamiento y la gestión de un gimnasio. Permite administrar usuarios, clases deportivas, inscripciones, pagos y saldos mediante un menú interactivo por consola.

El programa cuenta con diferentes tipos de usuarios, cada uno con permisos y funcionalidades específicas, e incorpora un sistema de seguridad mediante autenticación de doble factor (OTP) por correo electrónico.

## 2. Tipos de usuarios

La aplicación dispone de cuatro cuentas iniciales:

| Usuario | Rol | Funciones principales |
|---|---|---|
| admin | Administrador | Gestionar usuarios, clases y cartera. |
| entrenador | Entrenador | Crear, modificar y eliminar clases. |
| socio1 | Socio | Consultar clases, inscribirse y gestionar su cartera. |
| socio2 | Socio | Consultar clases, inscribirse y gestionar su cartera. |

Las contraseñas iniciales de todas las cuentas son `1234`.

## 3. Funcionalidades principales

### 🔐 Sistema de autenticación
- Inicio de sesión mediante usuario y contraseña.
- Autenticación de doble factor mediante código OTP de cuatro cifras.
- Envío del código OTP por correo electrónico.
- Bloqueo de cuentas después de tres intentos fallidos de contraseña.
- Posibilidad de bloquear y desbloquear usuarios desde el administrador.

### 📚 Gestión de clases
- Creación de un máximo de tres clases.
- Introducción del nombre, descripción, categoría, sala y fecha.
- Configuración del aforo máximo.
- Creación de hasta tres tipos de plazas por clase.
- Asignación de precios y número de plazas para cada tipo.
- Consulta de las clases disponibles.
- Visualización de la ocupación mediante una barra de progreso.
- Modificación y eliminación de clases.

### 📝 Gestión de inscripciones
- Inscripción de socios en las clases.
- Selección del tipo de plaza.
- Comprobación de plazas disponibles.
- Control del aforo máximo.
- Cancelación de inscripciones.
- Devolución del dinero si se cancela con al menos dos horas de antelación.
- Reembolso automático de las inscripciones cuando se elimina una clase.

### 💰 Cartera digital
- Consulta del saldo disponible.
- Ingreso de dinero.
- Retirada de dinero.
- Comprobación del saldo antes de realizar pagos.
- Reparto de los ingresos de las inscripciones:
  - 90 % para el entrenador.
  - 10 % para el administrador.

### ⚙️ Configuración
- Cambio de contraseña.
- Cambio de nombre de usuario.
- Comprobación de que el nuevo nombre no esté ocupado.

### 👥 Invitación de amigos
- Introducción del correo electrónico de un amigo.
- Comprobación básica del formato del correo.
- Almacenamiento y consulta de los amigos invitados.

## 4. Tecnologías utilizadas

- **Lenguaje:** Java.
- **Entrada de datos:** Scanner.
- **Comunicación por correo:** SMTP.
- **Seguridad de conexión:** SSL mediante SSLSocket.
- **Autenticación:** Código OTP de cuatro cifras.
- **Gestión de fechas:** LocalDateTime y Duration.
- **Codificación:** Base64.

## 5. Requisitos para ejecutar el programa

Para ejecutar FernanGym se necesita:

- Tener instalado Java JDK.
- Disponer de conexión a Internet.
- Tener una cuenta de Gmail configurada para el envío de códigos OTP.
- Disponer de una contraseña de aplicación de Google.

## 6. Configuración del correo electrónico

En el código fuente se deben configurar los siguientes valores:

- `CORREO_ENVIO`: dirección de Gmail utilizada para enviar los códigos.
- `CLAVE_APP`: contraseña de aplicación de Google.
- `mail1`, `mail2`, `mail3` y `mail4`: direcciones de correo donde recibirá el OTP cada usuario.

Es necesario utilizar una contraseña de aplicación válida de Google y no la contraseña habitual de la cuenta.

**Importante:** No se deben publicar contraseñas ni credenciales reales en repositorios públicos.

## 7. Cómo ejecutar el programa

1. Descargar o clonar el proyecto.
2. Abrir el archivo Java en un entorno de desarrollo (IDE).
3. Configurar los datos del correo electrónico.
4. Compilar y ejecutar el programa.

También se puede ejecutar desde una terminal:

```bash
javac fernangym_alejandro_ivan.java
java fernangym_alejandro_ivan
```

## 8. Estructura general

El programa está organizado en diferentes bloques de métodos:

- **Menús y entrada:** controla la navegación y la introducción de datos.
- **Login y OTP:** gestiona el acceso y la autenticación.
- **Administración:** controla usuarios, bloqueos y configuraciones.
- **Cartera y amigos:** gestiona los saldos y las invitaciones.
- **Clases e inscripciones:** controla las actividades, plazas, reservas y cancelaciones.
- **Acceso a variables:** contiene métodos para consultar y modificar los datos almacenados.

## 9. Limitaciones actuales

- Los datos se almacenan en variables estáticas, por lo que se pierden al cerrar el programa.
- El número máximo de clases está limitado a tres.
- Solo existen cuatro usuarios predefinidos.
- El sistema de correo requiere una configuración válida de Gmail.
- La validación de los correos electrónicos es básica.
- La aplicación funciona mediante consola y no dispone de interfaz gráfica.

## 10. Autoría

**Proyecto:** FernanGym  
**Lenguaje de programación:** Java  
**Tipo de aplicación:** Gestión de gimnasio por consola.