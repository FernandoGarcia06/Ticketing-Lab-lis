import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class SistemaTicket {

    private List<Incidencia> incidencias;
    private List<Equipo> equipos;
    private List<Tecnico> tecnicos;
    private Scanner scanner;
    private int siguienteIdIncidencia = 1;

    public SistemaTicket() {
        this.incidencias = new ArrayList<>();
        this.equipos = new ArrayList<>();
        this.tecnicos = new ArrayList<>();
        this.scanner = new Scanner(System.in);

        // Técnicos de ejemplo (ajusta el segundo parámetro según tu constructor)
        tecnicos.add(new Tecnico("Jose Antonio Vergara", "TECNICO"));
        tecnicos.add(new Tecnico("Kanye West", "TECNICO"));
    }

    public void iniciar() {
        int opcion;
        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Elige una opción: ");

            switch (opcion) {
                case 1:
                    menuConsultaIncidencias();
                    break;
                case 2:
                    registrarIncidencia();
                    break;
                case 3:
                    verReporteGeneral();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

            System.out.println();

        } while (opcion != 0);
    }

    // ================= MENÚ PRINCIPAL =================

    private void mostrarMenuPrincipal() {
        System.out.println("====================================");
        System.out.println("   SISTEMA DE TICKETING LAB-LIS");
        System.out.println("====================================");
        System.out.println("1. Consultar incidencias");
        System.out.println("2. Registrar nueva incidencia");
        System.out.println("3. Ver reportes");
        System.out.println("0. Salir");
    }

    // ================= REGISTRAR INCIDENCIA (HU01, RF03, RF04) =================

    private void registrarIncidencia() {
        System.out.println("---- Registrar nueva incidencia ----");

        int idEquipo = leerEntero("Número de equipo: ");
        Equipo equipo = buscarOcrearEquipo(idEquipo);

        String nombreReportante = leerTextoObligatorio("Nombre del reportante: ");

        System.out.println("Tipo de usuario:");
        System.out.println("1. Estudiante");
        System.out.println("2. Personal académico");
        int tipoUsuario = leerEntero("Elige una opción: ");

        Usuario reportante;
        // 👉 Si tus constructores son Estudiante(String nombre, String tipoUsuarios) deja así:
        if (tipoUsuario == 2) {
            reportante = new PersonalAcademico(nombreReportante, "PERSONAL_ACADEMICO");
        } else {
            reportante = new Estudiante(nombreReportante, "ESTUDIANTE");
        }

        String tipo = leerTextoObligatorio("Tipo de incidencia (hardware/software/red): ");
        String descripcion = leerTextoObligatorio("Descripción del problema: ");
        String prioridad = leerTextoObligatorio("Prioridad (baja/media/alta/critica): ");

        Incidencia nueva = new Incidencia(
                siguienteIdIncidencia++,
                descripcion,
                prioridad,
                tipo,
                equipo,
                reportante
        );

        incidencias.add(nueva);

        System.out.println("✅ Incidencia registrada con ID: " + nueva.getId());
    }

    private Equipo buscarOcrearEquipo(int idEquipo) {
        for (Equipo e : equipos) {
            if (e.getIdEquipo() == idEquipo) {
                return e;
            }
        }
        Equipo nuevo = new Equipo(idEquipo);
        equipos.add(nuevo);
        return nuevo;
    }

    // ================= CONSULTA DE INCIDENCIAS (HU02, HU05, HU06) =================

    private void menuConsultaIncidencias() {
        int opcion;
        do {
            System.out.println("---- Consultar incidencias ----");
            System.out.println("1. Ver todas las incidencias");
            System.out.println("2. Consultar incidencia por ID");
            System.out.println("3. Filtrar incidencias");
            System.out.println("0. Volver");

            opcion = leerEntero("Elige una opción: ");

            switch (opcion) {
                case 1:
                    listarTodasIncidencias();
                    break;
                case 2:
                    consultarIncidenciaPorId();
                    break;
                case 3:
                    filtrarIncidencias();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

            System.out.println();

        } while (opcion != 0);
    }

    private void listarTodasIncidencias() {
        if (incidencias.isEmpty()) {
            System.out.println("No hay incidencias registradas.");
            return;
        }

        for (Incidencia inc : incidencias) {
            System.out.println("------------------------------------");
            System.out.println(inc);
        }
    }

    private void consultarIncidenciaPorId() {
        int id = leerEntero("Ingresa el ID de la incidencia: ");
        Incidencia inc = buscarIncidenciaPorId(id);

        if (inc == null) {
            System.out.println("❌ Incidencia no encontrada.");
            return;
        }

        menuDetalleIncidencia(inc);
    }

    private Incidencia buscarIncidenciaPorId(int id) {
        for (Incidencia i : incidencias) {
            if (i.getId() == id) {
                return i;
            }
        }
        return null;
    }

    // ===== Submenú de una incidencia: cambiar estado, prioridad, historial, técnico =====

    private void menuDetalleIncidencia(Incidencia inc) {
        int opcion;

        do {
            System.out.println("====================================");
            System.out.println("   Detalles de la incidencia " + inc.getId());
            System.out.println("====================================");
            System.out.println(inc);
            System.out.println("------------------------------------");

            HistorialIncidencia ultimo = inc.getUltimoHistorial();
            if (ultimo != null) {
                System.out.println("Último cambio:");
                System.out.println(ultimo);
            }

            System.out.println("------------------------------------");
            System.out.println("1. Cambiar estado");
            System.out.println("2. Cambiar prioridad");
            System.out.println("3. Ver historial completo");
            System.out.println("4. Asignar técnico");
            System.out.println("0. Volver");

            opcion = leerEntero("Elige una opción: ");

            switch (opcion) {
                case 1:
                    cambiarEstadoIncidencia(inc);
                    break;
                case 2:
                    cambiarPrioridadIncidencia(inc);
                    break;
                case 3:
                    verHistorialIncidencia(inc);
                    break;
                case 4:
                    asignarTecnicoAIncidencia(inc);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

            System.out.println();

        } while (opcion != 0);
    }

    private void cambiarEstadoIncidencia(Incidencia inc) {
        System.out.println("---- Cambiar estado ----");
        String nuevoEstado = leerTextoObligatorio("Nuevo estado (ABIERTA/EN PROCESO/RESUELTA/CERRADA): ");
        String nota = leerTextoObligatorio("Nota del cambio: ");

        inc.registrarCambio(nuevoEstado, nota);

        System.out.println("✅ Estado actualizado.");
    }

    private void cambiarPrioridadIncidencia(Incidencia inc) {
        System.out.println("---- Cambiar prioridad ----");
        String nuevaPrioridad = leerTextoObligatorio("Nueva prioridad (baja/media/alta/critica): ");
        String nota = leerTextoObligatorio("Nota del cambio: ");

        inc.cambiarPrioridad(nuevaPrioridad, nota);

        System.out.println("✅ Prioridad actualizada.");
    }

    private void verHistorialIncidencia(Incidencia inc) {
        System.out.println("---- Historial de la incidencia " + inc.getId() + " ----");
        List<HistorialIncidencia> historial = inc.getHistorial();

        if (historial.isEmpty()) {
            System.out.println("No hay historial registrado.");
            return;
        }

        for (HistorialIncidencia h : historial) {
            System.out.println(h);
        }
    }

    private void asignarTecnicoAIncidencia(Incidencia inc) {
        System.out.println("---- Asignar técnico ----");

        Tecnico tecnico = seleccionarTecnico();
        if (tecnico == null) {
            System.out.println("No se asignó técnico.");
            return;
        }

        String nota = leerTextoObligatorio("Nota para el historial: ");
        inc.asignarTecnico(tecnico, nota);

        System.out.println("Tecnico asignado a la incidencia " + inc.getId());
    }

    private Tecnico seleccionarTecnico() {
        if (tecnicos.isEmpty()) {
            System.out.println("No hay tecnicos registrados.");
            return null;
        }

        System.out.println("Técnicos disponibles:");
        for (int i = 0; i < tecnicos.size(); i++) {
            System.out.println((i + 1) + ". " + tecnicos.get(i));
        }

        int opcion = leerEntero("Elige un tecnico (0 para cancelar): ");

        if (opcion <= 0 || opcion > tecnicos.size()) {
            return null;
        }

        return tecnicos.get(opcion - 1);
    }

    // ================= FILTROS (HU05, RF07) =================

    private void filtrarIncidencias() {
        System.out.println("---- Filtrar incidencias ----");
        System.out.println("1. Por estado");
        System.out.println("2. Por tipo");
        System.out.println("3. Por prioridad");
        System.out.println("4. Por técnico");
        System.out.println("5. Por equipo");

        int opcion = leerEntero("Elige una opción: ");

        List<Incidencia> resultado = new ArrayList<>();

        switch (opcion) {
            case 1: {
                String estado = leerTextoObligatorio("Estado: ");
                for (Incidencia i : incidencias) {
                    if (i.getEstado().equalsIgnoreCase(estado)) {
                        resultado.add(i);
                    }
                }
                break;
            }
            case 2: {
                String tipo = leerTextoObligatorio("Tipo (hardware/software/red): ");
                for (Incidencia i : incidencias) {
                    if (i.getTipo().equalsIgnoreCase(tipo)) {
                        resultado.add(i);
                    }
                }
                break;
            }
            case 3: {
                String prioridad = leerTextoObligatorio("Prioridad (baja/media/alta/critica): ");
                for (Incidencia i : incidencias) {
                    if (i.getPrioridad().equalsIgnoreCase(prioridad)) {
                        resultado.add(i);
                    }
                }
                break;
            }
            case 4: {
                Tecnico tecnico = seleccionarTecnico();
                if (tecnico != null) {
                    for (Incidencia i : incidencias) {
                        if (i.getTecnicoAsignado() == tecnico) {
                            resultado.add(i);
                        }
                    }
                }
                break;
            }
            case 5: {
                int idEquipo = leerEntero("ID del equipo: ");
                for (Incidencia i : incidencias) {
                    if (i.getEquipo().getIdEquipo() == idEquipo) {
                        resultado.add(i);
                    }
                }
                break;
            }
            default:
                System.out.println("Opción no válida.");
                return;
        }

        if (resultado.isEmpty()) {
            System.out.println("No se encontraron incidencias con ese filtro.");
        } else {
            System.out.println("---- Resultados del filtro ----");
            for (Incidencia i : resultado) {
                System.out.println("------------------------------------");
                System.out.println(i);
            }
        }
    }

    

    private void verReporteGeneral() {
        System.out.println("---- Reporte general de incidencias pendientes ----");

        List<Incidencia> pendientes = new ArrayList<>();
        for (Incidencia i : incidencias) {
            if (!i.getEstado().equalsIgnoreCase("CERRADA")) {
                pendientes.add(i);
            }
        }

        if (pendientes.isEmpty()) {
            System.out.println("No hay incidencias pendientes.");
            return;
        }

        
        Collections.sort(pendientes, new Comparator<Incidencia>() {
            


            public int compare(Incidencia a, Incidencia b) {
                int pa = prioridadValor(a.getPrioridad());
                int pb = prioridadValor(b.getPrioridad());
                return Integer.compare(pb, pa); // descendente
            }
        });

        System.out.println("Total de incidencias pendientes: " + pendientes.size());
        for (Incidencia i : pendientes) {
            System.out.println("ID: " + i.getId() +
                               " | Equipo: " + i.getEquipo().getIdEquipo() +
                               " | Prioridad: " + i.getPrioridad() +
                               " | Estado: " + i.getEstado());
        }
    }

    private int prioridadValor(String prioridad) {
        if (prioridad == null) return 0;
        String p = prioridad.toLowerCase();
        if (p.equals("critica") || p.equals("crítica")) return 4;
        if (p.equals("alta")) return 3;
        if (p.equals("media")) return 2;
        if (p.equals("baja")) return 1;
        return 0;
    }

   

    private int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String linea = scanner.nextLine();
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un número válido.");
            }
        }
    }

    private String leerTextoObligatorio(String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("Este campo no puede estar vacío.");
            }
        } while (texto.isEmpty());
        return texto;
    }
}
