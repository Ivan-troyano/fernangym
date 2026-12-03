import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.Base64;
import java.util.Scanner;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/**
 * FernanGym: gestion de clases, usuarios, cartera y doble factor OTP.
 */
public class fernangym_alejandro_ivan {

    static Scanner teclado = new Scanner(System.in);

    // ---------- CORREO GMAIL (PUERTO 465 SSL) ----------
    static final String HOST_SMTP = "smtp.gmail.com";
    static final int PUERTO_SMTP = 465;
    static final String CORREO_ENVIO = "itroagu2008@g.educaand.es";
    static final String CLAVE_APP = "clavede16letras";

    // ---------- USUARIOS (1 = admin, 2 = entrenador, 3 y 4 = socios) ----------
    static String user1 = "admin", user2 = "entrenador", user3 = "socio1", user4 = "socio2";
    static String pass1 = "1234", pass2 = "1234", pass3 = "1234", pass4 = "1234";

    // >>> PON AQUI LOS CORREOS REALES DONDE QUIERES RECIBIR EL CODIGO OTP <<<
    static String mail1 = "itroagu2008@g.educaand.es", mail2 = "correo.entrenador@gmail.com";
    static String mail3 = "correo.socio1@gmail.com", mail4 = "correo.socio2@gmail.com";

    static int fallos1 = 0, fallos2 = 0, fallos3 = 0, fallos4 = 0;
    static boolean bloqueado1 = false, bloqueado2 = false, bloqueado3 = false, bloqueado4 = false;
    static float saldo1 = 0f, saldo2 = 0f, saldo3 = 50f, saldo4 = 50f;
    static int usuarioActual = 0;

    // ---------- CLASES (maximo 3) ----------
    static boolean existeClase1 = false, existeClase2 = false, existeClase3 = false;
    static String nombreClase1 = "", nombreClase2 = "", nombreClase3 = "";
    static String descClase1 = "", descClase2 = "", descClase3 = "";
    static String catClase1 = "", catClase2 = "", catClase3 = "";
    static String salaClase1 = "", salaClase2 = "", salaClase3 = "";
    static String fechaClase1 = "", fechaClase2 = "", fechaClase3 = "";
    static int aforoClase1 = 0, aforoClase2 = 0, aforoClase3 = 0;
    static int inscritosClase1 = 0, inscritosClase2 = 0, inscritosClase3 = 0;
    static int numTiposClase1 = 0, numTiposClase2 = 0, numTiposClase3 = 0;

    // ---------- TIPOS DE PLAZA (3 clases x 3 tipos) ----------
    static String descTipoC1T1 = "", descTipoC1T2 = "", descTipoC1T3 = "";
    static String descTipoC2T1 = "", descTipoC2T2 = "", descTipoC2T3 = "";
    static String descTipoC3T1 = "", descTipoC3T2 = "", descTipoC3T3 = "";

    static int plazasTipoC1T1 = 0, plazasTipoC1T2 = 0, plazasTipoC1T3 = 0;
    static int plazasTipoC2T1 = 0, plazasTipoC2T2 = 0, plazasTipoC2T3 = 0;
    static int plazasTipoC3T1 = 0, plazasTipoC3T2 = 0, plazasTipoC3T3 = 0;

    static int ocupTipoC1T1 = 0, ocupTipoC1T2 = 0, ocupTipoC1T3 = 0;
    static int ocupTipoC2T1 = 0, ocupTipoC2T2 = 0, ocupTipoC2T3 = 0;
    static int ocupTipoC3T1 = 0, ocupTipoC3T2 = 0, ocupTipoC3T3 = 0;

    static float precioTipoC1T1 = 0f, precioTipoC1T2 = 0f, precioTipoC1T3 = 0f;
    static float precioTipoC2T1 = 0f, precioTipoC2T2 = 0f, precioTipoC2T3 = 0f;
    static float precioTipoC3T1 = 0f, precioTipoC3T2 = 0f, precioTipoC3T3 = 0f;

    // ---------- INSCRIPCIONES Y AMIGOS ----------
    static int inscSocio3C1 = -1, inscSocio3C2 = -1, inscSocio3C3 = -1;
    static int inscSocio4C1 = -1, inscSocio4C2 = -1, inscSocio4C3 = -1;

    static float pagadoSocio3C1 = 0f, pagadoSocio3C2 = 0f, pagadoSocio3C3 = 0f;
    static float pagadoSocio4C1 = 0f, pagadoSocio4C2 = 0f, pagadoSocio4C3 = 0f;

    static String amigosSocio3 = "", amigosSocio4 = "";

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarTitulo("FERNANGYM");
            opcion = menuInicio();
            if (opcion == 1 && loginConOtp()) {
                menuUsuario();
                usuarioActual = 0;
                System.out.println("Sesion cerrada.");
            }
        } while (opcion != 2);
        System.out.println("Hasta pronto.");
    }

    // ==================== MENUS Y ENTRADA ====================

    public static void mostrarTitulo(String texto) {
        System.out.println("");
        System.out.println("=== " + texto + " ===");
    }

    public static int menuInicio() {
        System.out.println("1. Iniciar sesion");
        System.out.println("2. Salir");
        return pedirEntero("Elige una opcion: ", 1, 2);
    }

    public static int menuSocio() {
        mostrarTitulo("MENU SOCIO");
        System.out.println("1. Mis clases");
        System.out.println("2. Clases");
        System.out.println("3. Cartera digital");
        System.out.println("4. Invita a un amigo");
        System.out.println("5. Configuracion");
        System.out.println("6. Cerrar sesion");
        return pedirEntero("Elige una opcion: ", 1, 6);
    }

    public static int menuEntrenador() {
        mostrarTitulo("MENU ENTRENADOR");
        System.out.println("1. Mis clases");
        System.out.println("2. Cartera digital");
        System.out.println("3. Configuracion");
        System.out.println("4. Cerrar sesion");
        return pedirEntero("Elige una opcion: ", 1, 4);
    }

    public static int menuAdmin() {
        mostrarTitulo("MENU ADMINISTRADOR");
        System.out.println("1. Panel de control");
        System.out.println("2. Clases");
        System.out.println("3. Cartera digital");
        System.out.println("4. Configuracion");
        System.out.println("5. Cerrar sesion");
        return pedirEntero("Elige una opcion: ", 1, 5);
    }

    public static String pedirTexto(String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = teclado.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("[ERROR] No puede estar vacio.");
            }
        } while (texto.isEmpty());
        return texto;
    }

    public static int pedirEntero(String mensaje, int min, int max) {
        int numero = 0;
        boolean valido = false;
        do {
            System.out.print(mensaje);
            String txt = teclado.nextLine().trim();
            try {
                numero = Integer.parseInt(txt);
                if (numero >= min && numero <= max) {
                    valido = true;
                } else {
                    System.out.println("[ERROR] Debe estar entre " + min + " y " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Introduce un numero entero.");
            }
        } while (!valido);
        return numero;
    }

    public static float pedirFloat(String mensaje, float min) {
        float cantidad = 0f;
        boolean valido = false;
        do {
            System.out.print(mensaje);
            String txt = teclado.nextLine().trim().replace(',', '.');
            try {
                cantidad = Float.parseFloat(txt);
                if (cantidad >= min) {
                    valido = true;
                } else {
                    System.out.println("[ERROR] Debe ser mayor o igual que " + min + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Introduce un numero valido.");
            }
        } while (!valido);
        return cantidad;
    }

    public static boolean pedirSiNo(String pregunta) {
        String resp;
        do {
            System.out.print(pregunta);
            resp = teclado.nextLine().trim().toLowerCase();
            if (!resp.equals("s") && !resp.equals("n")) {
                System.out.println("[ERROR] Responde solo 's' o 'n'.");
            }
        } while (!resp.equals("s") && !resp.equals("n"));
        return resp.equals("s");
    }

    public static String pedirFechaHora(String mensaje) {
        String fecha;
        while (true) {
            System.out.print(mensaje);
            fecha = teclado.nextLine().trim();
            try {
                LocalDateTime.parse(fecha);
                return fecha;
            } catch (DateTimeParseException e) {
                System.out.println("[ERROR] Usa formato YYYY-MM-DDTHH:MM (ej. 2026-12-20T18:00).");
            }
        }
    }

    public static String formatoEuros(float cantidad) {
        float redondeado = Math.round(cantidad * 100f) / 100f;
        return redondeado + " EUR";
    }

    // ==================== LOGIN Y OTP ====================

    public static String generarOtp() {
        int codigo = (int) (Math.random() * 9000) + 1000;
        return "" + codigo;
    }

    public static String aBase64(String texto) {
        return Base64.getEncoder().encodeToString(texto.getBytes());
    }

    public static boolean enviarOtpCorreo(String destino, String otp) {
        try {
            SSLSocketFactory factory = (SSLSocketFactory) SSLSocketFactory.getDefault();
            SSLSocket socket = (SSLSocket) factory.createSocket(HOST_SMTP, PUERTO_SMTP);
            socket.setSoTimeout(10000);

            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

            entrada.readLine();
            salida.println("EHLO fernangym");
            while (entrada.ready()) {
                entrada.readLine();
            }

            salida.println("AUTH LOGIN");
            entrada.readLine();
            salida.println(aBase64(CORREO_ENVIO));
            entrada.readLine();
            salida.println(aBase64(CLAVE_APP));
            String respLogin = entrada.readLine();

            if (respLogin == null || !respLogin.startsWith("235")) {
                socket.close();
                return false;
            }

            salida.println("MAIL FROM:<" + CORREO_ENVIO + ">");
            entrada.readLine();
            salida.println("RCPT TO:<" + destino + ">");
            entrada.readLine();
            salida.println("DATA");
            entrada.readLine();

            salida.println("Subject: Codigo OTP FernanGym");
            salida.println("");
            salida.println("Tu codigo OTP de 4 digitos es: " + otp);
            salida.println(".");

            String respEnvio = entrada.readLine();
            salida.println("QUIT");
            socket.close();

            return respEnvio != null && respEnvio.startsWith("250");
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean loginConOtp() {
        String nombre = pedirTexto("Usuario: ");
        int u = buscarUsuario(nombre);
        if (u == 0) {
            System.out.println("[ERROR] Usuario no existe.");
            return false;
        }
        if (getBloqueado(u)) {
            System.out.println("[ERROR] Usuario bloqueado.");
            return false;
        }

        String clave = pedirTexto("Contrasena: ");
        if (!clave.equals(getPass(u))) {
            if (u != 1) {
                int intentos = getFallos(u) + 1;
                setFallos(u, intentos);
                if (intentos >= 3) {
                    setBloqueado(u, true);
                    System.out.println("[ERROR] 3 fallos. Usuario bloqueado.");
                } else {
                    System.out.println("[ERROR] Contrasena incorrecta. Intentos restantes: " + (3 - intentos));
                }
            } else {
                System.out.println("[ERROR] Contrasena incorrecta.");
            }
            return false;
        }

        setFallos(u, 0);
        String otp = generarOtp();
        String destino = getMail(u);

        System.out.println("Enviando codigo OTP a " + destino + "...");
        if (!enviarOtpCorreo(destino, otp)) {
            System.out.println("[ERROR] No se pudo enviar el codigo OTP.");
            return false;
        }

        String escrito = pedirTexto("Escribe el codigo OTP de 4 digitos: ");
        if (!escrito.equals(otp)) {
            System.out.println("[ERROR] Codigo OTP incorrecto.");
            return false;
        }

        usuarioActual = u;
        System.out.println("Bienvenido, " + getUser(u) + " (" + nombreRol(u) + ").");
        return true;
    }

    public static void menuUsuario() {
        int op;
        if (usuarioActual == 1) {
            do {
                op = menuAdmin();
                if (op == 1) panelControl();
                else if (op == 2) listarClases(false);
                else if (op == 3) cartera();
                else if (op == 4) config();
            } while (op != 5);
        } else if (usuarioActual == 2) {
            do {
                op = menuEntrenador();
                if (op == 1) menuClasesEntrenador();
                else if (op == 2) cartera();
                else if (op == 3) config();
            } while (op != 4);
        } else {
            do {
                op = menuSocio();
                if (op == 1) listarClases(true);
                else if (op == 2) listarClases(false);
                else if (op == 3) cartera();
                else if (op == 4) invitarAmigo();
                else if (op == 5) config();
            } while (op != 6);
        }
    }

    // ==================== ADMIN, CONFIG, CARTERA Y AMIGOS ====================

    public static void panelControl() {
        int u;
        do {
            mostrarTitulo("PANEL DE CONTROL");
            for (int i = 1; i <= 4; i++) {
                String estado = getBloqueado(i) ? "BLOQUEADO" : "ACTIVO";
                System.out.println(i + ". " + getUser(i) + " (" + nombreRol(i) + ") - " + estado);
            }
            u = pedirEntero("Usuario (0 para volver): ", 0, 4);
            if (u == 1) {
                System.out.println("[ERROR] No se puede bloquear al admin.");
            } else if (u != 0) {
                System.out.println("1. Bloquear | 2. Desbloquear");
                int acc = pedirEntero("Opcion: ", 1, 2);
                if (acc == 1) {
                    setBloqueado(u, true);
                    System.out.println("Usuario bloqueado.");
                } else {
                    setBloqueado(u, false);
                    setFallos(u, 0);
                    System.out.println("Usuario desbloqueado.");
                }
            }
        } while (u != 0);
    }

    public static void config() {
        int op;
        do {
            mostrarTitulo("CONFIGURACION");
            System.out.println("1. Cambiar contrasena");
            System.out.println("2. Cambiar nombre de usuario");
            System.out.println("3. Volver");
            op = pedirEntero("Opcion: ", 1, 3);
            if (op == 1) {
                String actual = pedirTexto("Contrasena actual: ");
                if (actual.equals(getPass(usuarioActual))) {
                    setPass(usuarioActual, pedirTexto("Nueva contrasena: "));
                    System.out.println("Contrasena cambiada.");
                } else {
                    System.out.println("[ERROR] Contrasena actual incorrecta.");
                }
            } else if (op == 2) {
                String nuevo = pedirTexto("Nuevo nombre de usuario: ");
                if (buscarUsuario(nuevo) == 0) {
                    setUser(usuarioActual, nuevo);
                    System.out.println("Usuario actualizado.");
                } else {
                    System.out.println("[ERROR] Nombre ya en uso.");
                }
            }
        } while (op != 3);
    }

    public static void cartera() {
        int op;
        do {
            mostrarTitulo("CARTERA DIGITAL");
            System.out.println("Saldo: " + formatoEuros(getSaldo(usuarioActual)));
            System.out.println("1. Ingresar");
            System.out.println("2. Retirar");
            System.out.println("3. Volver");
            op = pedirEntero("Opcion: ", 1, 3);
            if (op == 1) {
                float cant = pedirFloat("Cantidad a ingresar: ", 0.01f);
                setSaldo(usuarioActual, getSaldo(usuarioActual) + cant);
                System.out.println("Ingreso realizado.");
            } else if (op == 2) {
                float cant = pedirFloat("Cantidad a retirar: ", 0.01f);
                if (cant > getSaldo(usuarioActual)) {
                    System.out.println("[ERROR] Saldo insuficiente.");
                } else {
                    setSaldo(usuarioActual, getSaldo(usuarioActual) - cant);
                    System.out.println("Retirada realizada.");
                }
            }
        } while (op != 3);
    }

    public static void invitarAmigo() {
        mostrarTitulo("INVITA A UN AMIGO");
        String correo = pedirTexto("Correo del amigo: ");
        if (!correo.contains("@") || !correo.contains(".")) {
            System.out.println("[ERROR] Correo no valido.");
        } else {
            String lista = getAmigos(usuarioActual);
            lista = lista.isEmpty() ? correo : lista + ", " + correo;
            setAmigos(usuarioActual, lista);
            System.out.println("Amigo anadido.");
        }
        String actual = getAmigos(usuarioActual);
        System.out.println("Amigos invitados: " + (actual.isEmpty() ? "ninguno" : actual));
    }

    // ==================== CLASES E INSCRIPCIONES ====================

    public static void menuClasesEntrenador() {
        int op;
        do {
            mostrarTitulo("MIS CLASES");
            System.out.println("1. Ver clases");
            System.out.println("2. Crear clase");
            System.out.println("3. Volver");
            op = pedirEntero("Opcion: ", 1, 3);
            if (op == 1) listarClases(false);
            else if (op == 2) crearClase();
        } while (op != 3);
    }

    public static void crearClase() {
        int c = 0;
        if (!existeClase1) c = 1;
        else if (!existeClase2) c = 2;
        else if (!existeClase3) c = 3;

        if (c == 0) {
            System.out.println("[ERROR] Ya hay 3 clases.");
            return;
        }

        mostrarTitulo("CREAR CLASE");
        setNombreClase(c, pedirTexto("Nombre: "));
        setDescClase(c, pedirTexto("Descripcion: "));
        setCatClase(c, pedirTexto("Categoria: "));
        setSalaClase(c, pedirTexto("Sala: "));
        setFechaClase(c, pedirFechaHora("Fecha y hora (YYYY-MM-DDTHH:MM): "));

        int aforo = pedirEntero("Aforo (1-500): ", 1, 500);
        setAforoClase(c, aforo);
        setInscritosClase(c, 0);

        int tipos = pedirEntero("Tipos de plaza (1-3): ", 1, 3);
        setNumTiposClase(c, tipos);

        for (int t = 1; t <= tipos; t++) {
            System.out.println("--- Tipo " + t + " ---");
            setDescTipo(c, t, pedirTexto("Descripcion: "));
            setPlazasTipo(c, t, pedirEntero("Plazas (1-" + aforo + "): ", 1, aforo));
            setOcupTipo(c, t, 0);
            setPrecioTipo(c, t, pedirFloat("Precio en EUR (0 = gratis): ", 0f));
        }

        setExisteClase(c, true);
        System.out.println("Clase creada.");
    }

    public static void listarClases(boolean soloInscritas) {
        int c;
        do {
            mostrarTitulo(soloInscritas ? "MIS CLASES" : "CLASES");
            int visibles = 0;
            for (int i = 1; i <= 3; i++) {
                if (claseVisible(i, soloInscritas)) {
                    System.out.println(i + ". " + getNombreClase(i) + " | " + getCatClase(i)
                            + " | " + getFechaClase(i) + " | Aforo: " + getAforoClase(i)
                            + " | Inscritos: " + getInscritosClase(i));
                    visibles++;
                }
            }
            if (visibles == 0) {
                System.out.println("No hay clases para mostrar.");
                return;
            }
            c = pedirEntero("Ver ficha de clase (0 para volver): ", 0, 3);
            if (c != 0) {
                if (claseVisible(c, soloInscritas)) {
                    verFicha(c);
                } else {
                    System.out.println("[ERROR] Clase no disponible.");
                }
            }
        } while (c != 0);
    }

    public static boolean claseVisible(int c, boolean soloInscritas) {
        if (!getExisteClase(c)) return false;
        if (soloInscritas && usuarioActual >= 3) {
            return getInsc(usuarioActual, c) != -1;
        }
        return true;
    }

    public static String barraOcupacion(int inscritos, int aforo) {
        int porc = (aforo > 0) ? (inscritos * 100 / aforo) : 0;
        int llenos = porc / 10;
        String barra = "[";
        for (int i = 0; i < 10; i++) {
            barra += (i < llenos) ? "#" : "-";
        }
        return barra + "] " + porc + "%";
    }

    public static void verFicha(int c) {
        boolean salir = false;
        while (!salir) {
            mostrarTitulo("FICHA DE CLASE");
            System.out.println("Nombre: " + getNombreClase(c));
            System.out.println("Descripcion: " + getDescClase(c));
            System.out.println("Categoria: " + getCatClase(c));
            System.out.println("Sala: " + getSalaClase(c));
            System.out.println("Fecha: " + getFechaClase(c));
            System.out.println("Ocupacion: " + barraOcupacion(getInscritosClase(c), getAforoClase(c)));

            for (int t = 1; t <= getNumTiposClase(c); t++) {
                int libres = getPlazasTipo(c, t) - getOcupTipo(c, t);
                System.out.println("  Tipo " + t + ": " + getDescTipo(c, t)
                        + " | Libres: " + libres
                        + " | Precio: " + formatoEuros(getPrecioTipo(c, t)));
            }

            if (usuarioActual >= 3) {
                System.out.println("1. Inscribirse | 2. Cancelar | 3. Volver");
                int op = pedirEntero("Opcion: ", 1, 3);
                if (op == 1) inscribirse(c);
                else if (op == 2) cancelar(c);
                else salir = true;
            } else {
                System.out.println("1. Modificar | 2. Eliminar | 3. Volver");
                int op = pedirEntero("Opcion: ", 1, 3);
                if (op == 1) modificarClase(c);
                else if (op == 2) salir = eliminarClase(c);
                else salir = true;
            }
        }
    }

    public static void inscribirse(int c) {
        if (LocalDateTime.parse(getFechaClase(c)).isBefore(LocalDateTime.now())) {
            System.out.println("[ERROR] La clase ya ha pasado.");
            return;
        }
        if (getInsc(usuarioActual, c) != -1) {
            System.out.println("[ERROR] Ya estas inscrito.");
            return;
        }
        if (getInscritosClase(c) >= getAforoClase(c)) {
            System.out.println("[ERROR] Clase completa.");
            return;
        }

        int tipo = pedirEntero("Tipo de plaza (1-" + getNumTiposClase(c) + "): ", 1, getNumTiposClase(c));
        if (getOcupTipo(c, tipo) >= getPlazasTipo(c, tipo)) {
            System.out.println("[ERROR] Tipo de plaza agotado.");
            return;
        }

        float precio = getPrecioTipo(c, tipo);
        if (getSaldo(usuarioActual) < precio) {
            System.out.println("[ERROR] Saldo insuficiente.");
            return;
        }

        setSaldo(usuarioActual, getSaldo(usuarioActual) - precio);
        setSaldo(2, getSaldo(2) + precio * 0.90f);
        setSaldo(1, getSaldo(1) + precio * 0.10f);

        setInscritosClase(c, getInscritosClase(c) + 1);
        setOcupTipo(c, tipo, getOcupTipo(c, tipo) + 1);
        setInsc(usuarioActual, c, tipo);
        setPagado(usuarioActual, c, precio);
        System.out.println("Inscripcion realizada.");
    }

    public static void cancelar(int c) {
        int tipo = getInsc(usuarioActual, c);
        if (tipo == -1) {
            System.out.println("[ERROR] No estas inscrito.");
            return;
        }
        if (pedirSiNo("Cancelar inscripcion? (s/n): ")) {
            long mins = Duration.between(LocalDateTime.now(), LocalDateTime.parse(getFechaClase(c))).toMinutes();
            float pagado = getPagado(usuarioActual, c);
            if (mins >= 120) {
                setSaldo(usuarioActual, getSaldo(usuarioActual) + pagado);
                setSaldo(2, getSaldo(2) - pagado * 0.90f);
                setSaldo(1, getSaldo(1) - pagado * 0.10f);
                System.out.println("Cancelada con devolucion.");
            } else {
                System.out.println("Cancelada sin devolucion (menos de 2 horas).");
            }
            setInscritosClase(c, getInscritosClase(c) - 1);
            setOcupTipo(c, tipo, getOcupTipo(c, tipo) - 1);
            setInsc(usuarioActual, c, -1);
            setPagado(usuarioActual, c, 0f);
        }
    }

    public static void modificarClase(int c) {
        int op;
        do {
            System.out.println("1. Nombre | 2. Descripcion | 3. Categoria | 4. Sala | 5. Fecha | 6. Volver");
            op = pedirEntero("Campo: ", 1, 6);
            if (op == 1) setNombreClase(c, pedirTexto("Nuevo nombre: "));
            else if (op == 2) setDescClase(c, pedirTexto("Nueva descripcion: "));
            else if (op == 3) setCatClase(c, pedirTexto("Nueva categoria: "));
            else if (op == 4) setSalaClase(c, pedirTexto("Nueva sala: "));
            else if (op == 5) setFechaClase(c, pedirFechaHora("Nueva fecha (YYYY-MM-DDTHH:MM): "));
        } while (op != 6);
    }

    public static boolean eliminarClase(int c) {
        if (!pedirSiNo("Eliminar esta clase? (s/n): ")) return false;
        for (int s = 3; s <= 4; s++) {
            if (getInsc(s, c) != -1) {
                float pag = getPagado(s, c);
                setSaldo(s, getSaldo(s) + pag);
                setSaldo(2, getSaldo(2) - pag * 0.90f);
                setSaldo(1, getSaldo(1) - pag * 0.10f);
                setInsc(s, c, -1);
                setPagado(s, c, 0f);
            }
        }
        setExisteClase(c, false);
        setInscritosClase(c, 0);
        System.out.println("Clase eliminada.");
        return true;
    }

    // ==================== ACCESO A VARIABLES ====================

    public static int buscarUsuario(String nombre) {
        if (nombre.equals(user1)) return 1;
        if (nombre.equals(user2)) return 2;
        if (nombre.equals(user3)) return 3;
        if (nombre.equals(user4)) return 4;
        return 0;
    }

    public static String nombreRol(int u) {
        if (u == 1) return "administrador";
        if (u == 2) return "entrenador";
        return "socio";
    }

    public static String getUser(int u) {
        if (u == 1) return user1;
        if (u == 2) return user2;
        if (u == 3) return user3;
        return user4;
    }

    public static void setUser(int u, String v) {
        if (u == 1) user1 = v;
        else if (u == 2) user2 = v;
        else if (u == 3) user3 = v;
        else if (u == 4) user4 = v;
    }

    public static String getPass(int u) {
        if (u == 1) return pass1;
        if (u == 2) return pass2;
        if (u == 3) return pass3;
        return pass4;
    }

    public static void setPass(int u, String v) {
        if (u == 1) pass1 = v;
        else if (u == 2) pass2 = v;
        else if (u == 3) pass3 = v;
        else if (u == 4) pass4 = v;
    }

    public static String getMail(int u) {
        if (u == 1) return mail1;
        if (u == 2) return mail2;
        if (u == 3) return mail3;
        return mail4;
    }

    public static int getFallos(int u) {
        if (u == 2) return fallos2;
        if (u == 3) return fallos3;
        if (u == 4) return fallos4;
        return fallos1;
    }

    public static void setFallos(int u, int v) {
        if (u == 1) fallos1 = v;
        else if (u == 2) fallos2 = v;
        else if (u == 3) fallos3 = v;
        else if (u == 4) fallos4 = v;
    }

    public static boolean getBloqueado(int u) {
        if (u == 2) return bloqueado2;
        if (u == 3) return bloqueado3;
        if (u == 4) return bloqueado4;
        return bloqueado1;
    }

    public static void setBloqueado(int u, boolean v) {
        if (u == 2) bloqueado2 = v;
        else if (u == 3) bloqueado3 = v;
        else if (u == 4) bloqueado4 = v;
    }

    public static float getSaldo(int u) {
        if (u == 1) return saldo1;
        if (u == 2) return saldo2;
        if (u == 3) return saldo3;
        return saldo4;
    }

    public static void setSaldo(int u, float v) {
        if (u == 1) saldo1 = v;
        else if (u == 2) saldo2 = v;
        else if (u == 3) saldo3 = v;
        else if (u == 4) saldo4 = v;
    }

    public static String getAmigos(int s) {
        return (s == 3) ? amigosSocio3 : amigosSocio4;
    }

    public static void setAmigos(int s, String v) {
        if (s == 3) amigosSocio3 = v;
        else if (s == 4) amigosSocio4 = v;
    }

    public static boolean getExisteClase(int c) {
        if (c == 1) return existeClase1;
        if (c == 2) return existeClase2;
        return existeClase3;
    }

    public static void setExisteClase(int c, boolean v) {
        if (c == 1) existeClase1 = v;
        else if (c == 2) existeClase2 = v;
        else if (c == 3) existeClase3 = v;
    }

    public static String getNombreClase(int c) {
        if (c == 1) return nombreClase1;
        if (c == 2) return nombreClase2;
        return nombreClase3;
    }

    public static void setNombreClase(int c, String v) {
        if (c == 1) nombreClase1 = v;
        else if (c == 2) nombreClase2 = v;
        else if (c == 3) nombreClase3 = v;
    }

    public static String getDescClase(int c) {
        if (c == 1) return descClase1;
        if (c == 2) return descClase2;
        return descClase3;
    }

    public static void setDescClase(int c, String v) {
        if (c == 1) descClase1 = v;
        else if (c == 2) descClase2 = v;
        else if (c == 3) descClase3 = v;
    }

    public static String getCatClase(int c) {
        if (c == 1) return catClase1;
        if (c == 2) return catClase2;
        return catClase3;
    }

    public static void setCatClase(int c, String v) {
        if (c == 1) catClase1 = v;
        else if (c == 2) catClase2 = v;
        else if (c == 3) catClase3 = v;
    }

    public static String getSalaClase(int c) {
        if (c == 1) return salaClase1;
        if (c == 2) return salaClase2;
        return salaClase3;
    }

    public static void setSalaClase(int c, String v) {
        if (c == 1) salaClase1 = v;
        else if (c == 2) salaClase2 = v;
        else if (c == 3) salaClase3 = v;
    }

    public static String getFechaClase(int c) {
        if (c == 1) return fechaClase1;
        if (c == 2) return fechaClase2;
        return fechaClase3;
    }

    public static void setFechaClase(int c, String v) {
        if (c == 1) fechaClase1 = v;
        else if (c == 2) fechaClase2 = v;
        else if (c == 3) fechaClase3 = v;
    }

    public static int getAforoClase(int c) {
        if (c == 1) return aforoClase1;
        if (c == 2) return aforoClase2;
        return aforoClase3;
    }

    public static void setAforoClase(int c, int v) {
        if (c == 1) aforoClase1 = v;
        else if (c == 2) aforoClase2 = v;
        else if (c == 3) aforoClase3 = v;
    }

    public static int getInscritosClase(int c) {
        if (c == 1) return inscritosClase1;
        if (c == 2) return inscritosClase2;
        return inscritosClase3;
    }

    public static void setInscritosClase(int c, int v) {
        if (c == 1) inscritosClase1 = v;
        else if (c == 2) inscritosClase2 = v;
        else if (c == 3) inscritosClase3 = v;
    }

    public static int getNumTiposClase(int c) {
        if (c == 1) return numTiposClase1;
        if (c == 2) return numTiposClase2;
        return numTiposClase3;
    }

    public static void setNumTiposClase(int c, int v) {
        if (c == 1) numTiposClase1 = v;
        else if (c == 2) numTiposClase2 = v;
        else if (c == 3) numTiposClase3 = v;
    }

    public static String getDescTipo(int c, int t) {
        int id = (c - 1) * 3 + t;
        if (id == 1) return descTipoC1T1;
        if (id == 2) return descTipoC1T2;
        if (id == 3) return descTipoC1T3;
        if (id == 4) return descTipoC2T1;
        if (id == 5) return descTipoC2T2;
        if (id == 6) return descTipoC2T3;
        if (id == 7) return descTipoC3T1;
        if (id == 8) return descTipoC3T2;
        return descTipoC3T3;
    }

    public static void setDescTipo(int c, int t, String v) {
        int id = (c - 1) * 3 + t;
        if (id == 1) descTipoC1T1 = v;
        else if (id == 2) descTipoC1T2 = v;
        else if (id == 3) descTipoC1T3 = v;
        else if (id == 4) descTipoC2T1 = v;
        else if (id == 5) descTipoC2T2 = v;
        else if (id == 6) descTipoC2T3 = v;
        else if (id == 7) descTipoC3T1 = v;
        else if (id == 8) descTipoC3T2 = v;
        else if (id == 9) descTipoC3T3 = v;
    }

    public static int getPlazasTipo(int c, int t) {
        int id = (c - 1) * 3 + t;
        if (id == 1) return plazasTipoC1T1;
        if (id == 2) return plazasTipoC1T2;
        if (id == 3) return plazasTipoC1T3;
        if (id == 4) return plazasTipoC2T1;
        if (id == 5) return plazasTipoC2T2;
        if (id == 6) return plazasTipoC2T3;
        if (id == 7) return plazasTipoC3T1;
        if (id == 8) return plazasTipoC3T2;
        return plazasTipoC3T3;
    }

    public static void setPlazasTipo(int c, int t, int v) {
        int id = (c - 1) * 3 + t;
        if (id == 1) plazasTipoC1T1 = v;
        else if (id == 2) plazasTipoC1T2 = v;
        else if (id == 3) plazasTipoC1T3 = v;
        else if (id == 4) plazasTipoC2T1 = v;
        else if (id == 5) plazasTipoC2T2 = v;
        else if (id == 6) plazasTipoC2T3 = v;
        else if (id == 7) plazasTipoC3T1 = v;
        else if (id == 8) plazasTipoC3T2 = v;
        else if (id == 9) plazasTipoC3T3 = v;
    }

    public static int getOcupTipo(int c, int t) {
        int id = (c - 1) * 3 + t;
        if (id == 1) return ocupTipoC1T1;
        if (id == 2) return ocupTipoC1T2;
        if (id == 3) return ocupTipoC1T3;
        if (id == 4) return ocupTipoC2T1;
        if (id == 5) return ocupTipoC2T2;
        if (id == 6) return ocupTipoC2T3;
        if (id == 7) return ocupTipoC3T1;
        if (id == 8) return ocupTipoC3T2;
        return ocupTipoC3T3;
    }

    public static void setOcupTipo(int c, int t, int v) {
        int id = (c - 1) * 3 + t;
        if (id == 1) ocupTipoC1T1 = v;
        else if (id == 2) ocupTipoC1T2 = v;
        else if (id == 3) ocupTipoC1T3 = v;
        else if (id == 4) ocupTipoC2T1 = v;
        else if (id == 5) ocupTipoC2T2 = v;
        else if (id == 6) ocupTipoC2T3 = v;
        else if (id == 7) ocupTipoC3T1 = v;
        else if (id == 8) ocupTipoC3T2 = v;
        else if (id == 9) ocupTipoC3T3 = v;
    }

    public static float getPrecioTipo(int c, int t) {
        int id = (c - 1) * 3 + t;
        if (id == 1) return precioTipoC1T1;
        if (id == 2) return precioTipoC1T2;
        if (id == 3) return precioTipoC1T3;
        if (id == 4) return precioTipoC2T1;
        if (id == 5) return precioTipoC2T2;
        if (id == 6) return precioTipoC2T3;
        if (id == 7) return precioTipoC3T1;
        if (id == 8) return precioTipoC3T2;
        return precioTipoC3T3;
    }

    public static void setPrecioTipo(int c, int t, float v) {
        int id = (c - 1) * 3 + t;
        if (id == 1) precioTipoC1T1 = v;
        else if (id == 2) precioTipoC1T2 = v;
        else if (id == 3) precioTipoC1T3 = v;
        else if (id == 4) precioTipoC2T1 = v;
        else if (id == 5) precioTipoC2T2 = v;
        else if (id == 6) precioTipoC2T3 = v;
        else if (id == 7) precioTipoC3T1 = v;
        else if (id == 8) precioTipoC3T2 = v;
        else if (id == 9) precioTipoC3T3 = v;
    }

    public static int getInsc(int s, int c) {
        int id = (s - 3) * 3 + c;
        if (id == 1) return inscSocio3C1;
        if (id == 2) return inscSocio3C2;
        if (id == 3) return inscSocio3C3;
        if (id == 4) return inscSocio4C1;
        if (id == 5) return inscSocio4C2;
        return inscSocio4C3;
    }

    public static void setInsc(int s, int c, int v) {
        int id = (s - 3) * 3 + c;
        if (id == 1) inscSocio3C1 = v;
        else if (id == 2) inscSocio3C2 = v;
        else if (id == 3) inscSocio3C3 = v;
        else if (id == 4) inscSocio4C1 = v;
        else if (id == 5) inscSocio4C2 = v;
        else if (id == 6) inscSocio4C3 = v;
    }

    public static float getPagado(int s, int c) {
        int id = (s - 3) * 3 + c;
        if (id == 1) return pagadoSocio3C1;
        if (id == 2) return pagadoSocio3C2;
        if (id == 3) return pagadoSocio3C3;
        if (id == 4) return pagadoSocio4C1;
        if (id == 5) return pagadoSocio4C2;
        return pagadoSocio4C3;
    }

    public static void setPagado(int s, int c, float v) {
        int id = (s - 3) * 3 + c;
        if (id == 1) pagadoSocio3C1 = v;
        else if (id == 2) pagadoSocio3C2 = v;
        else if (id == 3) pagadoSocio3C3 = v;
        else if (id == 4) pagadoSocio4C1 = v;
        else if (id == 5) pagadoSocio4C2 = v;
        else if (id == 6) pagadoSocio4C3 = v;
    }
}