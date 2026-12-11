import java.io.*;
import java.time.*;
import java.util.*;
import javax.net.ssl.*;

/**
 * fernangym: programa para gestionar el gimnasio
 */
public class fernangym_alejandro_ivan {

    Scanner sc = new Scanner(System.in);

    // datos del correo para mandar el otp
    String servidorCorreo = "smtp.gmail.com";
    int puertoCorreo = 465;
    String correoRemitente = "itroagu2008@g.educaand.es";
    String claveAplicacionGmail = "clavede16letras";

    // usuarios: 1 admin, 2 entrenador, 3 socio1, 4 socio2
    // con 3 fallos el usuario se bloquea

    String nombreAdmin = "admin";
    String contrasenaAdmin = "1234";
    String correoAdmin = "itroagu2008@g.educaand.es";
    int fallosAdmin = 0;
    float saldoAdmin = 0f;

    String nombreEntrenador = "entrenador";
    String contrasenaEntrenador = "1234";
    String correoEntrenador = "correo.entrenador@gmail.com";
    int fallosEntrenador = 0;
    float saldoEntrenador = 0f;

    String nombreSocio1 = "socio1";
    String contrasenaSocio1 = "1234";
    String correoSocio1 = "correo.socio1@gmail.com";
    int fallosSocio1 = 0;
    float saldoSocio1 = 50f;
    String amigosInvitadosSocio1 = "";

    String nombreSocio2 = "socio2";
    String contrasenaSocio2 = "1234";
    String correoSocio2 = "correo.socio2@gmail.com";
    int fallosSocio2 = 0;
    float saldoSocio2 = 50f;
    String amigosInvitadosSocio2 = "";

    // usuario que ha iniciado sesion (0 = nadie)
    int usuarioConectado = 0;

    // clases (maximo 3)

    boolean existeClase1 = false;
    String nombreClase1 = "";
    String descripcionClase1 = "";
    String categoriaClase1 = "";
    String salaClase1 = "";
    String fechaClase1 = "";
    int aforoClase1 = 0;
    int numeroTiposClase1 = 0;

    boolean existeClase2 = false;
    String nombreClase2 = "";
    String descripcionClase2 = "";
    String categoriaClase2 = "";
    String salaClase2 = "";
    String fechaClase2 = "";
    int aforoClase2 = 0;
    int numeroTiposClase2 = 0;

    boolean existeClase3 = false;
    String nombreClase3 = "";
    String descripcionClase3 = "";
    String categoriaClase3 = "";
    String salaClase3 = "";
    String fechaClase3 = "";
    int aforoClase3 = 0;
    int numeroTiposClase3 = 0;

    // tipos de plaza de cada clase (maximo 3 por clase)

    String descripcionTipo1Clase1 = "";
    int plazasTipo1Clase1 = 0;
    int ocupadasTipo1Clase1 = 0;
    float precioTipo1Clase1 = 0f;

    String descripcionTipo2Clase1 = "";
    int plazasTipo2Clase1 = 0;
    int ocupadasTipo2Clase1 = 0;
    float precioTipo2Clase1 = 0f;

    String descripcionTipo3Clase1 = "";
    int plazasTipo3Clase1 = 0;
    int ocupadasTipo3Clase1 = 0;
    float precioTipo3Clase1 = 0f;

    String descripcionTipo1Clase2 = "";
    int plazasTipo1Clase2 = 0;
    int ocupadasTipo1Clase2 = 0;
    float precioTipo1Clase2 = 0f;

    String descripcionTipo2Clase2 = "";
    int plazasTipo2Clase2 = 0;
    int ocupadasTipo2Clase2 = 0;
    float precioTipo2Clase2 = 0f;

    String descripcionTipo3Clase2 = "";
    int plazasTipo3Clase2 = 0;
    int ocupadasTipo3Clase2 = 0;
    float precioTipo3Clase2 = 0f;

    String descripcionTipo1Clase3 = "";
    int plazasTipo1Clase3 = 0;
    int ocupadasTipo1Clase3 = 0;
    float precioTipo1Clase3 = 0f;

    String descripcionTipo2Clase3 = "";
    int plazasTipo2Clase3 = 0;
    int ocupadasTipo2Clase3 = 0;
    float precioTipo2Clase3 = 0f;

    String descripcionTipo3Clase3 = "";
    int plazasTipo3Clase3 = 0;
    int ocupadasTipo3Clase3 = 0;
    float precioTipo3Clase3 = 0f;

    // tipo de plaza de cada socio en cada clase (0 = no apuntado)
    int tipoPlazaSocio1Clase1 = 0;
    int tipoPlazaSocio1Clase2 = 0;
    int tipoPlazaSocio1Clase3 = 0;
    int tipoPlazaSocio2Clase1 = 0;
    int tipoPlazaSocio2Clase2 = 0;
    int tipoPlazaSocio2Clase3 = 0;

    public static void main(String[] args) {
        // creamos el programa y lo arrancamos
        fernangym_alejandro_ivan programa = new fernangym_alejandro_ivan();
        programa.iniciar();
    }

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n=== FERNANGYM ===");
            System.out.println("1. Iniciar sesion");
            System.out.println("2. Salir");
            opcion = pedirEntero("Elige una opcion: ", 1, 2);

            if (opcion == 1 && iniciarSesion()) {
                // menu segun el rol
                if (usuarioConectado == 1) {
                    menuAdmin();
                } else if (usuarioConectado == 2) {
                    menuEntrenador();
                } else {
                    menuSocio();
                }
                usuarioConectado = 0;
                System.out.println("Sesion cerrada.");
            }
        } while (opcion != 2);
        System.out.println("Hasta pronto.");
    }

    // funciones para pedir datos

    public String pedirTexto(String mensaje) {
        String texto = "";
        while (texto.isEmpty()) {
            System.out.print(mensaje);
            texto = sc.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("[ERROR] No puede estar vacio.");
            }
        }
        return texto;
    }

    public int pedirEntero(String mensaje, int minimo, int maximo) {
        int numero = 0;
        boolean correcto = false;
        while (!correcto) {
            System.out.print(mensaje);
            String texto = sc.nextLine().trim();

            // miramos que solo tenga cifras
            boolean soloCifras = !texto.isEmpty() && texto.length() < 10;
            for (int i = 0; i < texto.length(); i++) {
                if (texto.charAt(i) < '0' || texto.charAt(i) > '9') {
                    soloCifras = false;
                }
            }

            if (!soloCifras) {
                System.out.println("[ERROR] Introduce un numero entero.");
            } else {
                numero = Integer.parseInt(texto);
                if (numero >= minimo && numero <= maximo) {
                    correcto = true;
                } else {
                    System.out.println("[ERROR] Debe estar entre " + minimo + " y " + maximo + ".");
                }
            }
        }
        return numero;
    }

    public float pedirDecimal(String mensaje, float minimo) {
        float numero = 0f;
        boolean correcto = false;
        while (!correcto) {
            System.out.print(mensaje);
            // por si pone coma en vez de punto
            String texto = sc.nextLine().trim().replace(',', '.');

            // miramos que solo tenga cifras y como mucho un punto
            boolean valido = !texto.isEmpty() && texto.length() < 10 && !texto.equals(".");
            int puntos = 0;
            for (int i = 0; i < texto.length(); i++) {
                if (texto.charAt(i) == '.') {
                    puntos++;
                } else if (texto.charAt(i) < '0' || texto.charAt(i) > '9') {
                    valido = false;
                }
            }
            if (puntos > 1) {
                valido = false;
            }

            if (!valido) {
                System.out.println("[ERROR] Introduce un numero valido.");
            } else {
                numero = Float.parseFloat(texto);
                if (numero >= minimo) {
                    correcto = true;
                } else {
                    System.out.println("[ERROR] Debe ser mayor o igual que " + minimo + ".");
                }
            }
        }
        return numero;
    }

    public boolean pedirSiNo(String pregunta) {
        String respuesta = "";
        while (!respuesta.equals("s") && !respuesta.equals("n")) {
            System.out.print(pregunta);
            respuesta = sc.nextLine().trim().toLowerCase();
        }
        return respuesta.equals("s");
    }

    // pide la fecha por partes y la devuelve como texto (ej. 2026-12-20T18:00)
    public String pedirFecha(String mensaje) {
        System.out.println(mensaje);
        int anio = pedirEntero("Anio: ", 2024, 2100);
        int mes = pedirEntero("Mes (1-12): ", 1, 12);
        // dias que tiene ese mes
        int diasDelMes = LocalDate.of(anio, mes, 1).lengthOfMonth();
        int dia = pedirEntero("Dia (1-" + diasDelMes + "): ", 1, diasDelMes);
        int hora = pedirEntero("Hora (0-23): ", 0, 23);
        int minutos = pedirEntero("Minutos (0-59): ", 0, 59);
        return LocalDateTime.of(anio, mes, dia, hora, minutos).toString();
    }

    // login con otp

    // manda el codigo al correo, devuelve true si se ha enviado
    // aqui el try catch es obligatorio: java no deja conectarse a internet sin el
    // y asi si falla la conexion el programa no se cierra
    public boolean enviarCodigoOtp(String correoDestino, String codigo) {
        try {
            SSLSocket conexion = (SSLSocket) SSLSocketFactory.getDefault().createSocket(servidorCorreo, puertoCorreo);
            conexion.setSoTimeout(10000);
            BufferedReader respuestaServidor = new BufferedReader(new InputStreamReader(conexion.getInputStream()));
            PrintWriter enviarAlServidor = new PrintWriter(conexion.getOutputStream(), true);

            // saludo del servidor
            respuestaServidor.readLine();

            // leemos todas las lineas de respuesta
            enviarAlServidor.println("EHLO fernangym");
            String linea = respuestaServidor.readLine();
            while (linea != null && linea.startsWith("250-")) {
                linea = respuestaServidor.readLine();
            }

            // login en gmail (va en base64)
            enviarAlServidor.println("AUTH LOGIN");
            respuestaServidor.readLine();
            enviarAlServidor.println(Base64.getEncoder().encodeToString(correoRemitente.getBytes()));
            respuestaServidor.readLine();
            enviarAlServidor.println(Base64.getEncoder().encodeToString(claveAplicacionGmail.getBytes()));
            String respuestaLogin = respuestaServidor.readLine();

            // 235 = login correcto
            if (respuestaLogin == null || !respuestaLogin.startsWith("235")) {
                conexion.close();
                return false;
            }

            enviarAlServidor.println("MAIL FROM:<" + correoRemitente + ">");
            respuestaServidor.readLine();
            enviarAlServidor.println("RCPT TO:<" + correoDestino + ">");
            respuestaServidor.readLine();
            enviarAlServidor.println("DATA");
            respuestaServidor.readLine();

            // el mensaje acaba con un punto
            enviarAlServidor.println("Subject: Codigo OTP FernanGym");
            enviarAlServidor.println("");
            enviarAlServidor.println("Tu codigo OTP de 4 digitos es: " + codigo);
            enviarAlServidor.println(".");
            String respuestaEnvio = respuestaServidor.readLine();

            enviarAlServidor.println("QUIT");
            conexion.close();

            // 250 = enviado
            return respuestaEnvio != null && respuestaEnvio.startsWith("250");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean iniciarSesion() {
        String nombre = pedirTexto("Usuario: ");
        int numeroUsuario = buscarUsuario(nombre);
        if (numeroUsuario == 0) {
            System.out.println("[ERROR] Usuario no existe.");
            return false;
        }
        if (getFallos(numeroUsuario) >= 3) {
            System.out.println("[ERROR] Usuario bloqueado.");
            return false;
        }

        String contrasena = pedirTexto("Contrasena: ");
        if (!contrasena.equals(getContrasena(numeroUsuario))) {
            // al admin no se le bloquea
            if (numeroUsuario == 1) {
                System.out.println("[ERROR] Contrasena incorrecta.");
            } else {
                int fallos = getFallos(numeroUsuario) + 1;
                setFallos(numeroUsuario, fallos);
                if (fallos >= 3) {
                    System.out.println("[ERROR] 3 fallos. Usuario bloqueado.");
                } else {
                    System.out.println("[ERROR] Contrasena incorrecta. Intentos restantes: " + (3 - fallos));
                }
            }
            return false;
        }
        // reiniciamos los fallos
        setFallos(numeroUsuario, 0);

        // codigo aleatorio de 4 cifras
        String codigoOtp = "" + ((int) (Math.random() * 9000) + 1000);
        String correoDestino = getCorreo(numeroUsuario);

        // si el correo no funciona: comentar el envio por correo y descomentar el modo prueba

        // envio por correo
//        System.out.println("Enviando codigo OTP a " + correoDestino + "...");
//        if (!enviarCodigoOtp(correoDestino, codigoOtp)) {
//            System.out.println("[ERROR] No se pudo enviar el codigo OTP.");
//            return false;
//        }
        // fin envio por correo

        // modo prueba (muestra el codigo en pantalla)
         System.out.println("[MODO PRUEBA] Tu codigo OTP es: " + codigoOtp);
        // fin modo prueba

        String codigoEscrito = pedirTexto("Escribe el codigo OTP de 4 digitos: ");
        if (!codigoEscrito.equals(codigoOtp)) {
            System.out.println("[ERROR] Codigo OTP incorrecto.");
            return false;
        }

        usuarioConectado = numeroUsuario;
        System.out.println("Bienvenido, " + nombre + ".");
        return true;
    }

    // menus

    public void menuAdmin() {
        int opcion;
        do {
            System.out.println("\n=== MENU ADMINISTRADOR ===");
            System.out.println("1. Panel de control");
            System.out.println("2. Clases");
            System.out.println("3. Cartera digital");
            System.out.println("4. Configuracion");
            System.out.println("5. Cerrar sesion");
            opcion = pedirEntero("Elige una opcion: ", 1, 5);
            switch (opcion) {
                case 1 -> panelControl();
                case 2 -> verClases(false);
                case 3 -> carteraDigital();
                case 4 -> configuracion();
            }
        } while (opcion != 5);
    }

    public void menuEntrenador() {
        int opcion;
        do {
            System.out.println("\n=== MENU ENTRENADOR ===");
            System.out.println("1. Ver mis clases");
            System.out.println("2. Crear clase");
            System.out.println("3. Cartera digital");
            System.out.println("4. Configuracion");
            System.out.println("5. Cerrar sesion");
            opcion = pedirEntero("Elige una opcion: ", 1, 5);
            switch (opcion) {
                case 1 -> verClases(false);
                case 2 -> crearClase();
                case 3 -> carteraDigital();
                case 4 -> configuracion();
            }
        } while (opcion != 5);
    }

    public void menuSocio() {
        int opcion;
        do {
            System.out.println("\n=== MENU SOCIO ===");
            System.out.println("1. Mis clases");
            System.out.println("2. Clases");
            System.out.println("3. Cartera digital");
            System.out.println("4. Invita a un amigo");
            System.out.println("5. Configuracion");
            System.out.println("6. Cerrar sesion");
            opcion = pedirEntero("Elige una opcion: ", 1, 6);
            switch (opcion) {
                case 1 -> verClases(true);
                case 2 -> verClases(false);
                case 3 -> carteraDigital();
                case 4 -> invitarAmigo();
                case 5 -> configuracion();
            }
        } while (opcion != 6);
    }

    // opciones de los menus

    // bloquear o desbloquear usuarios (solo admin)
    public void panelControl() {
        int numeroUsuario;
        do {
            System.out.println("\n=== PANEL DE CONTROL ===");
            for (int i = 1; i <= 4; i++) {
                String rol = "socio";
                if (i == 1) {
                    rol = "administrador";
                } else if (i == 2) {
                    rol = "entrenador";
                }
                String estado = "ACTIVO";
                if (getFallos(i) >= 3) {
                    estado = "BLOQUEADO";
                }
                System.out.println(i + ". " + getNombre(i) + " (" + rol + ") - " + estado);
            }

            numeroUsuario = pedirEntero("Usuario (0 para volver): ", 0, 4);
            if (numeroUsuario == 1) {
                System.out.println("[ERROR] No se puede bloquear al admin.");
            } else if (numeroUsuario != 0) {
                System.out.println("1. Bloquear | 2. Desbloquear");
                int accion = pedirEntero("Opcion: ", 1, 2);
                // bloquear = poner 3 fallos
                if (accion == 1) {
                    setFallos(numeroUsuario, 3);
                    System.out.println("Usuario bloqueado.");
                } else {
                    setFallos(numeroUsuario, 0);
                    System.out.println("Usuario desbloqueado.");
                }
            }
        } while (numeroUsuario != 0);
    }

    public void configuracion() {
        int opcion;
        do {
            System.out.println("\n=== CONFIGURACION ===");
            System.out.println("1. Cambiar contrasena");
            System.out.println("2. Cambiar nombre de usuario");
            System.out.println("3. Volver");
            opcion = pedirEntero("Opcion: ", 1, 3);

            if (opcion == 1) {
                String contrasenaActual = pedirTexto("Contrasena actual: ");
                if (contrasenaActual.equals(getContrasena(usuarioConectado))) {
                    setContrasena(usuarioConectado, pedirTexto("Nueva contrasena: "));
                    System.out.println("Contrasena cambiada.");
                } else {
                    System.out.println("[ERROR] Contrasena actual incorrecta.");
                }
            } else if (opcion == 2) {
                String nuevoNombre = pedirTexto("Nuevo nombre de usuario: ");
                // que no exista ya ese nombre
                if (buscarUsuario(nuevoNombre) == 0) {
                    setNombre(usuarioConectado, nuevoNombre);
                    System.out.println("Usuario actualizado.");
                } else {
                    System.out.println("[ERROR] Nombre ya en uso.");
                }
            }
        } while (opcion != 3);
    }

    public void carteraDigital() {
        int opcion;
        do {
            System.out.println("\n=== CARTERA DIGITAL ===");
            System.out.printf("Saldo: %.2f EUR\n", getSaldo(usuarioConectado));
            System.out.println("1. Ingresar");
            System.out.println("2. Retirar");
            System.out.println("3. Volver");
            opcion = pedirEntero("Opcion: ", 1, 3);

            if (opcion == 1) {
                float cantidad = pedirDecimal("Cantidad a ingresar: ", 0.01f);
                setSaldo(usuarioConectado, getSaldo(usuarioConectado) + cantidad);
                System.out.println("Ingreso realizado.");
            } else if (opcion == 2) {
                float cantidad = pedirDecimal("Cantidad a retirar: ", 0.01f);
                if (cantidad > getSaldo(usuarioConectado)) {
                    System.out.println("[ERROR] Saldo insuficiente.");
                } else {
                    setSaldo(usuarioConectado, getSaldo(usuarioConectado) - cantidad);
                    System.out.println("Retirada realizada.");
                }
            }
        } while (opcion != 3);
    }

    public void invitarAmigo() {
        System.out.println("\n=== INVITA A UN AMIGO ===");

        // lista de amigos del socio
        String amigosInvitados;
        if (usuarioConectado == 3) {
            amigosInvitados = amigosInvitadosSocio1;
        } else {
            amigosInvitados = amigosInvitadosSocio2;
        }

        String correoAmigo = pedirTexto("Correo del amigo: ");
        // tiene que tener @ y punto
        if (!correoAmigo.contains("@") || !correoAmigo.contains(".")) {
            System.out.println("[ERROR] Correo no valido.");
        } else {
            if (amigosInvitados.isEmpty()) {
                amigosInvitados = correoAmigo;
            } else {
                amigosInvitados = amigosInvitados + ", " + correoAmigo;
            }
            System.out.println("Amigo anadido.");
        }

        // guardamos la lista
        if (usuarioConectado == 3) {
            amigosInvitadosSocio1 = amigosInvitados;
        } else {
            amigosInvitadosSocio2 = amigosInvitados;
        }

        if (amigosInvitados.isEmpty()) {
            System.out.println("Amigos invitados: ninguno");
        } else {
            System.out.println("Amigos invitados: " + amigosInvitados);
        }
    }

    // clases e inscripciones

    public void crearClase() {
        // buscamos un hueco libre
        int numeroClase = 0;
        if (!existeClase1) {
            numeroClase = 1;
        } else if (!existeClase2) {
            numeroClase = 2;
        } else if (!existeClase3) {
            numeroClase = 3;
        }
        if (numeroClase == 0) {
            System.out.println("[ERROR] Ya hay 3 clases.");
            return;
        }

        System.out.println("\n=== CREAR CLASE ===");
        String nombre = pedirTexto("Nombre: ");
        String descripcion = pedirTexto("Descripcion: ");
        String categoria = pedirTexto("Categoria: ");
        String sala = pedirTexto("Sala: ");
        String fecha = pedirFecha("Fecha de la clase:");
        int aforo = pedirEntero("Aforo (1-500): ", 1, 500);
        int numeroTipos = pedirEntero("Tipos de plaza (1-3): ", 1, 3);
        guardarClase(numeroClase, nombre, descripcion, categoria, sala, fecha, aforo, numeroTipos);

        for (int tipo = 1; tipo <= numeroTipos; tipo++) {
            System.out.println("--- Tipo " + tipo + " ---");
            String descripcionTipo = pedirTexto("Descripcion: ");
            int plazas = pedirEntero("Plazas (1-" + aforo + "): ", 1, aforo);
            float precio = pedirDecimal("Precio en EUR (0 = gratis): ", 0f);
            guardarTipoPlaza(numeroClase, tipo, descripcionTipo, plazas, precio);
        }

        setExisteClase(numeroClase, true);
        System.out.println("Clase creada.");
    }

    // si es true solo salen las clases del socio
    public void verClases(boolean soloLasMias) {
        int numeroClase;
        do {
            if (soloLasMias) {
                System.out.println("\n=== MIS CLASES ===");
            } else {
                System.out.println("\n=== CLASES ===");
            }

            int clasesMostradas = 0;
            for (int i = 1; i <= 3; i++) {
                if (sePuedeVerClase(i, soloLasMias)) {
                    System.out.println(i + ". " + getNombreClase(i) + " | " + getCategoriaClase(i)
                            + " | " + getFechaClase(i) + " | Aforo: " + getAforoClase(i)
                            + " | Inscritos: " + contarInscritos(i));
                    clasesMostradas++;
                }
            }
            if (clasesMostradas == 0) {
                System.out.println("No hay clases para mostrar.");
                return;
            }

            numeroClase = pedirEntero("Ver ficha de clase (0 para volver): ", 0, 3);
            if (numeroClase != 0) {
                if (sePuedeVerClase(numeroClase, soloLasMias)) {
                    verFicha(numeroClase);
                } else {
                    System.out.println("[ERROR] Clase no disponible.");
                }
            }
        } while (numeroClase != 0);
    }

    public boolean sePuedeVerClase(int numeroClase, boolean soloLasMias) {
        if (!getExisteClase(numeroClase)) {
            return false;
        }
        if (soloLasMias && usuarioConectado >= 3) {
            return getTipoPlazaSocio(usuarioConectado, numeroClase) != 0;
        }
        return true;
    }

    // total de inscritos de una clase
    public int contarInscritos(int numeroClase) {
        int total = 0;
        for (int tipo = 1; tipo <= getNumeroTipos(numeroClase); tipo++) {
            total = total + getOcupadasTipo(numeroClase, tipo);
        }
        return total;
    }

    public void verFicha(int numeroClase) {
        boolean salir = false;
        while (!salir) {
            System.out.println("\n=== FICHA DE CLASE ===");
            System.out.println("Nombre: " + getNombreClase(numeroClase));
            System.out.println("Descripcion: " + getDescripcionClase(numeroClase));
            System.out.println("Categoria: " + getCategoriaClase(numeroClase));
            System.out.println("Sala: " + getSalaClase(numeroClase));
            System.out.println("Fecha: " + getFechaClase(numeroClase));

            // barra de ocupacion (cada # es un 10%)
            int porcentaje = contarInscritos(numeroClase) * 100 / getAforoClase(numeroClase);
            String barra = "[";
            for (int i = 0; i < 10; i++) {
                if (i < porcentaje / 10) {
                    barra = barra + "#";
                } else {
                    barra = barra + "-";
                }
            }
            System.out.println("Ocupacion: " + barra + "] " + porcentaje + "%");

            for (int tipo = 1; tipo <= getNumeroTipos(numeroClase); tipo++) {
                int plazasLibres = getPlazasTipo(numeroClase, tipo) - getOcupadasTipo(numeroClase, tipo);
                System.out.printf("  Tipo %d: %s | Libres: %d | Precio: %.2f EUR\n", tipo,
                        getDescripcionTipo(numeroClase, tipo), plazasLibres, getPrecioTipo(numeroClase, tipo));
            }

            // el socio se apunta o cancela, los demas modifican o eliminan
            if (usuarioConectado >= 3) {
                System.out.println("1. Inscribirse | 2. Cancelar | 3. Volver");
                int opcion = pedirEntero("Opcion: ", 1, 3);
                if (opcion == 1) {
                    inscribirse(numeroClase);
                } else if (opcion == 2) {
                    cancelarInscripcion(numeroClase);
                } else {
                    salir = true;
                }
            } else {
                System.out.println("1. Modificar | 2. Eliminar | 3. Volver");
                int opcion = pedirEntero("Opcion: ", 1, 3);
                if (opcion == 1) {
                    modificarClase(numeroClase);
                } else if (opcion == 2) {
                    // si se elimina salimos
                    salir = eliminarClase(numeroClase);
                } else {
                    salir = true;
                }
            }
        }
    }

    public void inscribirse(int numeroClase) {
        LocalDateTime fechaClase = LocalDateTime.parse(getFechaClase(numeroClase));
        if (fechaClase.isBefore(LocalDateTime.now())) {
            System.out.println("[ERROR] La clase ya ha pasado.");
            return;
        }
        if (getTipoPlazaSocio(usuarioConectado, numeroClase) != 0) {
            System.out.println("[ERROR] Ya estas inscrito.");
            return;
        }
        if (contarInscritos(numeroClase) >= getAforoClase(numeroClase)) {
            System.out.println("[ERROR] Clase completa.");
            return;
        }

        int numeroTipos = getNumeroTipos(numeroClase);
        int tipo = pedirEntero("Tipo de plaza (1-" + numeroTipos + "): ", 1, numeroTipos);
        if (getOcupadasTipo(numeroClase, tipo) >= getPlazasTipo(numeroClase, tipo)) {
            System.out.println("[ERROR] Tipo de plaza agotado.");
            return;
        }

        float precio = getPrecioTipo(numeroClase, tipo);
        if (getSaldo(usuarioConectado) < precio) {
            System.out.println("[ERROR] Saldo insuficiente.");
            return;
        }

        // 90% para el entrenador y 10% para el admin
        setSaldo(usuarioConectado, getSaldo(usuarioConectado) - precio);
        saldoEntrenador = saldoEntrenador + precio * 0.90f;
        saldoAdmin = saldoAdmin + precio * 0.10f;

        setOcupadasTipo(numeroClase, tipo, getOcupadasTipo(numeroClase, tipo) + 1);
        setTipoPlazaSocio(usuarioConectado, numeroClase, tipo);
        System.out.println("Inscripcion realizada.");
    }

    public void cancelarInscripcion(int numeroClase) {
        int tipo = getTipoPlazaSocio(usuarioConectado, numeroClase);
        if (tipo == 0) {
            System.out.println("[ERROR] No estas inscrito.");
            return;
        }
        if (!pedirSiNo("Cancelar inscripcion? (s/n): ")) {
            return;
        }

        // devolucion solo si faltan 2 horas o mas
        LocalDateTime fechaClase = LocalDateTime.parse(getFechaClase(numeroClase));
        if (fechaClase.isAfter(LocalDateTime.now().plusHours(2))) {
            devolverDinero(usuarioConectado, getPrecioTipo(numeroClase, tipo));
            System.out.println("Cancelada con devolucion.");
        } else {
            System.out.println("Cancelada sin devolucion (menos de 2 horas).");
        }

        setOcupadasTipo(numeroClase, tipo, getOcupadasTipo(numeroClase, tipo) - 1);
        setTipoPlazaSocio(usuarioConectado, numeroClase, 0);
    }

    // devuelve el dinero al socio
    public void devolverDinero(int numeroSocio, float precio) {
        setSaldo(numeroSocio, getSaldo(numeroSocio) + precio);
        saldoEntrenador = saldoEntrenador - precio * 0.90f;
        saldoAdmin = saldoAdmin - precio * 0.10f;
    }

    public void modificarClase(int numeroClase) {
        // datos actuales de la clase
        String nombre = getNombreClase(numeroClase);
        String descripcion = getDescripcionClase(numeroClase);
        String categoria = getCategoriaClase(numeroClase);
        String sala = getSalaClase(numeroClase);
        String fecha = getFechaClase(numeroClase);

        int opcion;
        do {
            System.out.println("1. Nombre | 2. Descripcion | 3. Categoria | 4. Sala | 5. Fecha | 6. Volver");
            opcion = pedirEntero("Campo: ", 1, 6);
            switch (opcion) {
                case 1 -> nombre = pedirTexto("Nuevo nombre: ");
                case 2 -> descripcion = pedirTexto("Nueva descripcion: ");
                case 3 -> categoria = pedirTexto("Nueva categoria: ");
                case 4 -> sala = pedirTexto("Nueva sala: ");
                case 5 -> fecha = pedirFecha("Nueva fecha:");
            }
        } while (opcion != 6);

        guardarClase(numeroClase, nombre, descripcion, categoria, sala, fecha,
                getAforoClase(numeroClase), getNumeroTipos(numeroClase));
        System.out.println("Clase modificada.");
    }

    public boolean eliminarClase(int numeroClase) {
        if (!pedirSiNo("Eliminar esta clase? (s/n): ")) {
            return false;
        }

        // devolvemos el dinero a los apuntados
        for (int numeroSocio = 3; numeroSocio <= 4; numeroSocio++) {
            int tipo = getTipoPlazaSocio(numeroSocio, numeroClase);
            if (tipo != 0) {
                devolverDinero(numeroSocio, getPrecioTipo(numeroClase, tipo));
                setTipoPlazaSocio(numeroSocio, numeroClase, 0);
            }
        }

        setExisteClase(numeroClase, false);
        System.out.println("Clase eliminada.");
        return true;
    }

    // datos de usuarios segun su numero

    public int buscarUsuario(String nombre) {
        if (nombre.equals(nombreAdmin)) {
            return 1;
        } else if (nombre.equals(nombreEntrenador)) {
            return 2;
        } else if (nombre.equals(nombreSocio1)) {
            return 3;
        } else if (nombre.equals(nombreSocio2)) {
            return 4;
        } else {
            return 0;
        }
    }

    public String getNombre(int numeroUsuario) {
        if (numeroUsuario == 1) {
            return nombreAdmin;
        } else if (numeroUsuario == 2) {
            return nombreEntrenador;
        } else if (numeroUsuario == 3) {
            return nombreSocio1;
        } else {
            return nombreSocio2;
        }
    }

    public void setNombre(int numeroUsuario, String nuevoNombre) {
        if (numeroUsuario == 1) {
            nombreAdmin = nuevoNombre;
        } else if (numeroUsuario == 2) {
            nombreEntrenador = nuevoNombre;
        } else if (numeroUsuario == 3) {
            nombreSocio1 = nuevoNombre;
        } else {
            nombreSocio2 = nuevoNombre;
        }
    }

    public String getContrasena(int numeroUsuario) {
        if (numeroUsuario == 1) {
            return contrasenaAdmin;
        } else if (numeroUsuario == 2) {
            return contrasenaEntrenador;
        } else if (numeroUsuario == 3) {
            return contrasenaSocio1;
        } else {
            return contrasenaSocio2;
        }
    }

    public void setContrasena(int numeroUsuario, String nuevaContrasena) {
        if (numeroUsuario == 1) {
            contrasenaAdmin = nuevaContrasena;
        } else if (numeroUsuario == 2) {
            contrasenaEntrenador = nuevaContrasena;
        } else if (numeroUsuario == 3) {
            contrasenaSocio1 = nuevaContrasena;
        } else {
            contrasenaSocio2 = nuevaContrasena;
        }
    }

    public String getCorreo(int numeroUsuario) {
        if (numeroUsuario == 1) {
            return correoAdmin;
        } else if (numeroUsuario == 2) {
            return correoEntrenador;
        } else if (numeroUsuario == 3) {
            return correoSocio1;
        } else {
            return correoSocio2;
        }
    }

    public int getFallos(int numeroUsuario) {
        if (numeroUsuario == 1) {
            return fallosAdmin;
        } else if (numeroUsuario == 2) {
            return fallosEntrenador;
        } else if (numeroUsuario == 3) {
            return fallosSocio1;
        } else {
            return fallosSocio2;
        }
    }

    public void setFallos(int numeroUsuario, int fallos) {
        if (numeroUsuario == 1) {
            fallosAdmin = fallos;
        } else if (numeroUsuario == 2) {
            fallosEntrenador = fallos;
        } else if (numeroUsuario == 3) {
            fallosSocio1 = fallos;
        } else {
            fallosSocio2 = fallos;
        }
    }

    public float getSaldo(int numeroUsuario) {
        if (numeroUsuario == 1) {
            return saldoAdmin;
        } else if (numeroUsuario == 2) {
            return saldoEntrenador;
        } else if (numeroUsuario == 3) {
            return saldoSocio1;
        } else {
            return saldoSocio2;
        }
    }

    public void setSaldo(int numeroUsuario, float saldo) {
        if (numeroUsuario == 1) {
            saldoAdmin = saldo;
        } else if (numeroUsuario == 2) {
            saldoEntrenador = saldo;
        } else if (numeroUsuario == 3) {
            saldoSocio1 = saldo;
        } else {
            saldoSocio2 = saldo;
        }
    }

    // datos de clases

    public boolean getExisteClase(int numeroClase) {
        if (numeroClase == 1) {
            return existeClase1;
        } else if (numeroClase == 2) {
            return existeClase2;
        } else {
            return existeClase3;
        }
    }

    public void setExisteClase(int numeroClase, boolean existe) {
        if (numeroClase == 1) {
            existeClase1 = existe;
        } else if (numeroClase == 2) {
            existeClase2 = existe;
        } else {
            existeClase3 = existe;
        }
    }

    // guarda todos los datos de una clase
    public void guardarClase(int numeroClase, String nombre, String descripcion, String categoria,
                             String sala, String fecha, int aforo, int numeroTipos) {
        if (numeroClase == 1) {
            nombreClase1 = nombre;
            descripcionClase1 = descripcion;
            categoriaClase1 = categoria;
            salaClase1 = sala;
            fechaClase1 = fecha;
            aforoClase1 = aforo;
            numeroTiposClase1 = numeroTipos;
        } else if (numeroClase == 2) {
            nombreClase2 = nombre;
            descripcionClase2 = descripcion;
            categoriaClase2 = categoria;
            salaClase2 = sala;
            fechaClase2 = fecha;
            aforoClase2 = aforo;
            numeroTiposClase2 = numeroTipos;
        } else {
            nombreClase3 = nombre;
            descripcionClase3 = descripcion;
            categoriaClase3 = categoria;
            salaClase3 = sala;
            fechaClase3 = fecha;
            aforoClase3 = aforo;
            numeroTiposClase3 = numeroTipos;
        }
    }

    public String getNombreClase(int numeroClase) {
        if (numeroClase == 1) {
            return nombreClase1;
        } else if (numeroClase == 2) {
            return nombreClase2;
        } else {
            return nombreClase3;
        }
    }

    public String getDescripcionClase(int numeroClase) {
        if (numeroClase == 1) {
            return descripcionClase1;
        } else if (numeroClase == 2) {
            return descripcionClase2;
        } else {
            return descripcionClase3;
        }
    }

    public String getCategoriaClase(int numeroClase) {
        if (numeroClase == 1) {
            return categoriaClase1;
        } else if (numeroClase == 2) {
            return categoriaClase2;
        } else {
            return categoriaClase3;
        }
    }

    public String getSalaClase(int numeroClase) {
        if (numeroClase == 1) {
            return salaClase1;
        } else if (numeroClase == 2) {
            return salaClase2;
        } else {
            return salaClase3;
        }
    }

    public String getFechaClase(int numeroClase) {
        if (numeroClase == 1) {
            return fechaClase1;
        } else if (numeroClase == 2) {
            return fechaClase2;
        } else {
            return fechaClase3;
        }
    }

    public int getAforoClase(int numeroClase) {
        if (numeroClase == 1) {
            return aforoClase1;
        } else if (numeroClase == 2) {
            return aforoClase2;
        } else {
            return aforoClase3;
        }
    }

    public int getNumeroTipos(int numeroClase) {
        if (numeroClase == 1) {
            return numeroTiposClase1;
        } else if (numeroClase == 2) {
            return numeroTiposClase2;
        } else {
            return numeroTiposClase3;
        }
    }

    // datos de tipos de plaza
    // posicion del 1 al 9 segun clase y tipo

    // tambien pone las ocupadas a 0
    public void guardarTipoPlaza(int numeroClase, int tipo, String descripcion, int plazas, float precio) {
        int posicion = (numeroClase - 1) * 3 + tipo;
        if (posicion == 1) {
            descripcionTipo1Clase1 = descripcion;
            plazasTipo1Clase1 = plazas;
            precioTipo1Clase1 = precio;
        } else if (posicion == 2) {
            descripcionTipo2Clase1 = descripcion;
            plazasTipo2Clase1 = plazas;
            precioTipo2Clase1 = precio;
        } else if (posicion == 3) {
            descripcionTipo3Clase1 = descripcion;
            plazasTipo3Clase1 = plazas;
            precioTipo3Clase1 = precio;
        } else if (posicion == 4) {
            descripcionTipo1Clase2 = descripcion;
            plazasTipo1Clase2 = plazas;
            precioTipo1Clase2 = precio;
        } else if (posicion == 5) {
            descripcionTipo2Clase2 = descripcion;
            plazasTipo2Clase2 = plazas;
            precioTipo2Clase2 = precio;
        } else if (posicion == 6) {
            descripcionTipo3Clase2 = descripcion;
            plazasTipo3Clase2 = plazas;
            precioTipo3Clase2 = precio;
        } else if (posicion == 7) {
            descripcionTipo1Clase3 = descripcion;
            plazasTipo1Clase3 = plazas;
            precioTipo1Clase3 = precio;
        } else if (posicion == 8) {
            descripcionTipo2Clase3 = descripcion;
            plazasTipo2Clase3 = plazas;
            precioTipo2Clase3 = precio;
        } else {
            descripcionTipo3Clase3 = descripcion;
            plazasTipo3Clase3 = plazas;
            precioTipo3Clase3 = precio;
        }
        setOcupadasTipo(numeroClase, tipo, 0);
    }

    public String getDescripcionTipo(int numeroClase, int tipo) {
        int posicion = (numeroClase - 1) * 3 + tipo;
        if (posicion == 1) {
            return descripcionTipo1Clase1;
        } else if (posicion == 2) {
            return descripcionTipo2Clase1;
        } else if (posicion == 3) {
            return descripcionTipo3Clase1;
        } else if (posicion == 4) {
            return descripcionTipo1Clase2;
        } else if (posicion == 5) {
            return descripcionTipo2Clase2;
        } else if (posicion == 6) {
            return descripcionTipo3Clase2;
        } else if (posicion == 7) {
            return descripcionTipo1Clase3;
        } else if (posicion == 8) {
            return descripcionTipo2Clase3;
        } else {
            return descripcionTipo3Clase3;
        }
    }

    public int getPlazasTipo(int numeroClase, int tipo) {
        int posicion = (numeroClase - 1) * 3 + tipo;
        if (posicion == 1) {
            return plazasTipo1Clase1;
        } else if (posicion == 2) {
            return plazasTipo2Clase1;
        } else if (posicion == 3) {
            return plazasTipo3Clase1;
        } else if (posicion == 4) {
            return plazasTipo1Clase2;
        } else if (posicion == 5) {
            return plazasTipo2Clase2;
        } else if (posicion == 6) {
            return plazasTipo3Clase2;
        } else if (posicion == 7) {
            return plazasTipo1Clase3;
        } else if (posicion == 8) {
            return plazasTipo2Clase3;
        } else {
            return plazasTipo3Clase3;
        }
    }

    public float getPrecioTipo(int numeroClase, int tipo) {
        int posicion = (numeroClase - 1) * 3 + tipo;
        if (posicion == 1) {
            return precioTipo1Clase1;
        } else if (posicion == 2) {
            return precioTipo2Clase1;
        } else if (posicion == 3) {
            return precioTipo3Clase1;
        } else if (posicion == 4) {
            return precioTipo1Clase2;
        } else if (posicion == 5) {
            return precioTipo2Clase2;
        } else if (posicion == 6) {
            return precioTipo3Clase2;
        } else if (posicion == 7) {
            return precioTipo1Clase3;
        } else if (posicion == 8) {
            return precioTipo2Clase3;
        } else {
            return precioTipo3Clase3;
        }
    }

    public int getOcupadasTipo(int numeroClase, int tipo) {
        int posicion = (numeroClase - 1) * 3 + tipo;
        if (posicion == 1) {
            return ocupadasTipo1Clase1;
        } else if (posicion == 2) {
            return ocupadasTipo2Clase1;
        } else if (posicion == 3) {
            return ocupadasTipo3Clase1;
        } else if (posicion == 4) {
            return ocupadasTipo1Clase2;
        } else if (posicion == 5) {
            return ocupadasTipo2Clase2;
        } else if (posicion == 6) {
            return ocupadasTipo3Clase2;
        } else if (posicion == 7) {
            return ocupadasTipo1Clase3;
        } else if (posicion == 8) {
            return ocupadasTipo2Clase3;
        } else {
            return ocupadasTipo3Clase3;
        }
    }

    public void setOcupadasTipo(int numeroClase, int tipo, int ocupadas) {
        int posicion = (numeroClase - 1) * 3 + tipo;
        if (posicion == 1) {
            ocupadasTipo1Clase1 = ocupadas;
        } else if (posicion == 2) {
            ocupadasTipo2Clase1 = ocupadas;
        } else if (posicion == 3) {
            ocupadasTipo3Clase1 = ocupadas;
        } else if (posicion == 4) {
            ocupadasTipo1Clase2 = ocupadas;
        } else if (posicion == 5) {
            ocupadasTipo2Clase2 = ocupadas;
        } else if (posicion == 6) {
            ocupadasTipo3Clase2 = ocupadas;
        } else if (posicion == 7) {
            ocupadasTipo1Clase3 = ocupadas;
        } else if (posicion == 8) {
            ocupadasTipo2Clase3 = ocupadas;
        } else {
            ocupadasTipo3Clase3 = ocupadas;
        }
    }

    // inscripciones de los socios
    // posicion del 1 al 6 segun socio y clase

    public int getTipoPlazaSocio(int numeroSocio, int numeroClase) {
        int posicion = (numeroSocio - 3) * 3 + numeroClase;
        if (posicion == 1) {
            return tipoPlazaSocio1Clase1;
        } else if (posicion == 2) {
            return tipoPlazaSocio1Clase2;
        } else if (posicion == 3) {
            return tipoPlazaSocio1Clase3;
        } else if (posicion == 4) {
            return tipoPlazaSocio2Clase1;
        } else if (posicion == 5) {
            return tipoPlazaSocio2Clase2;
        } else {
            return tipoPlazaSocio2Clase3;
        }
    }

    public void setTipoPlazaSocio(int numeroSocio, int numeroClase, int tipo) {
        int posicion = (numeroSocio - 3) * 3 + numeroClase;
        if (posicion == 1) {
            tipoPlazaSocio1Clase1 = tipo;
        } else if (posicion == 2) {
            tipoPlazaSocio1Clase2 = tipo;
        } else if (posicion == 3) {
            tipoPlazaSocio1Clase3 = tipo;
        } else if (posicion == 4) {
            tipoPlazaSocio2Clase1 = tipo;
        } else if (posicion == 5) {
            tipoPlazaSocio2Clase2 = tipo;
        } else {
            tipoPlazaSocio2Clase3 = tipo;
        }
    }
}
