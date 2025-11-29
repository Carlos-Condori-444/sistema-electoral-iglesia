package Sistema_Votos.app;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;

import Sistema_Votos.dominio.Activa;
import Sistema_Votos.dominio.BallotBox;
import Sistema_Votos.dominio.Candidato;
import Sistema_Votos.dominio.Cerrada;
import Sistema_Votos.dominio.Eleccion;
import Sistema_Votos.dominio.EleccionFactory;
import Sistema_Votos.dominio.Ministerio;
import Sistema_Votos.dominio.Voto;
import Sistema_Votos.infra.ConfiguracionSistema;
import Sistema_Votos.notificaciones.NotificarCorreo;
import Sistema_Votos.notificaciones.NotificarSMS;
import Sistema_Votos.proceso.AdminObserver;
import Sistema_Votos.proceso.AuditoriaObserver;
import Sistema_Votos.proceso.JuradoObserver;
import Sistema_Votos.proceso.ProcesoVotacion;
import Sistema_Votos.reglas.ConteoNormal;
import Sistema_Votos.reglas.ConteoSegundaVuelta;
import Sistema_Votos.reglas.ReglaCompuesta;
import Sistema_Votos.reglas.ValidacionBlancoNulo;
import Sistema_Votos.reglas.ValidacionEdadJNI;
import Sistema_Votos.reglas.ValidacionMaxN;
import Sistema_Votos.reportes.ReporteFacade;
import Sistema_Votos.seguridad.VotoServiceProxy;
import Sistema_Votos.servicio.VotoService;

public class Main {
    // “Repos” in-memory para la demo
    private static final Map<String,Ministerio> ministerios = new LinkedHashMap<>();
    private static final Map<String,List<Candidato>> candidatos = new LinkedHashMap<>();

    // Motor de proceso y servicios
    private static final BallotBox ballotBox = new BallotBox();
    private static final ProcesoVotacion eventos = new ProcesoVotacion();
    private static final VotoService realService = new VotoService();
    private static final VotoServiceProxy votoProxy = new VotoServiceProxy(realService);

    // Elecciones
    private static Eleccion eleccionJNI;
    private static Eleccion eleccionSegundaVuelta; // se crea solo si aplica

    // Tokens emitidos a miembros
    private static final Map<String,String> tokensPorMiembro = new HashMap<>();

    public static void main(String[] args) {
        seedData();
        wiringObservers();
        menuLoop();
    }

    private static void seedData(){
        var cfg = ConfiguracionSistema.getInstance();
        Ministerio jni = new Ministerio("M-JNI", "JNI", cfg.getMax("JNI"), true);
        ministerios.put(jni.getId(), jni);

        // Puedes agregar más ministerios aquí si deseas ampliar
        candidatos.put(jni.getId(), new ArrayList<>(List.of(
            new Candidato("C1","Ana Sánchez", jni.getId()),
            new Candidato("C2","Bruno López", jni.getId()),
            new Candidato("C3","Carla Díaz", jni.getId()),
            new Candidato("C4","Daniela Rojas", jni.getId()),
            new Candidato("C5","Esteban Cruz", jni.getId()),
            new Candidato("C6","Fernanda Vega", jni.getId()),
            new Candidato("C7","Gonzalo Paredes", jni.getId()),
            new Candidato("C8","Hilda León", jni.getId())
        )));

        // Elección de Primera Vuelta: JNI
        eleccionJNI = EleccionFactory.crear("Primera", "E-JNI-2025", jni);
        eleccionJNI.setRegla(new ReglaCompuesta()
                .agregar(new ValidacionMaxN())
                .agregar(new ValidacionBlancoNulo())
                .agregar(new ValidacionEdadJNI()));
        eleccionJNI.setEstrategiaConteo(new ConteoSegundaVuelta(5)); // detecta empate 5° vs 6°
        eleccionJNI.setEstado(new Activa());
    }

    private static void wiringObservers(){
        eventos.attach(new AdminObserver(new NotificarCorreo(), "admin@iglesia.com"));
        eventos.attach(new JuradoObserver(new NotificarSMS(), "+51999000000"));
        eventos.attach(new AuditoriaObserver(new NotificarCorreo(), "auditoria@iglesia.com"));
    }

    // -------------------- UI de Consola --------------------
    private static void menuLoop(){
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("\n===== VOTACIONES (Consola) =====");
            System.out.println("1) Registrar miembro (genera ballot_token)");
            System.out.println("2) Listar candidatos por ministerio");
            System.out.println("3) Emitir voto (con token)");
            System.out.println("4) Ver resultado parcial");
            System.out.println("5) Cerrar elección y generar acta");
            System.out.println("6) Salir");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();

            try{
                switch (op){
                    case "1" -> registrarMiembro(sc);
                    case "2" -> listarCandidatos(sc);
                    case "3" -> emitirVoto(sc);
                    case "4" -> verParcial();
                    case "5" -> cerrarYActa();
                    case "6" -> { System.out.println("Fin."); return; }
                    default -> System.out.println("Opción inválida.");
                }
            }catch(Exception e){
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void registrarMiembro(Scanner sc){
        System.out.print("DNI (8): "); String dni = sc.nextLine().trim();
        System.out.print("DV (1): "); String dv = sc.nextLine().trim();
        System.out.print("Edad: "); int edad = Integer.parseInt(sc.nextLine().trim());

        String miembroId = "miembro-"+dni+"-"+dv;
        String token = ballotBox.generarToken(miembroId, edad);
        tokensPorMiembro.put(miembroId, token);

        System.out.println(">> Token asignado: " + token);
    }

    private static void listarCandidatos(Scanner sc){
        String mid = elegirMinisterio(sc);
        List<Candidato> lista = candidatos.get(mid);
        Ministerio m = ministerios.get(mid);
        System.out.println("\nCandidatos de " + m + ":");
        for (int i=0;i<lista.size();i++){
            System.out.printf("  %d) %s\n", i+1, lista.get(i).getNombreCompleto());
        }
    }

    private static void emitirVoto(Scanner sc){
        System.out.print("Ingrese su ballot_token: ");
        String token = sc.nextLine().trim();
        if(!ballotBox.validarToken(token)){
            System.out.println("Token inválido/no registrado."); return;
        }
        String mid = elegirMinisterio(sc);
        Ministerio m = ministerios.get(mid);
        List<Candidato> lista = candidatos.get(mid);

        // Mostrar candidatos
        System.out.println("Puede elegir hasta " + m.getMaxSelecciones() + " candidatos. Separe con coma. Enter para BLANCO.");
        for (int i=0;i<lista.size();i++){
            System.out.printf("  %d) %s\n", i+1, lista.get(i).getNombreCompleto());
        }
        System.out.print("Selección (ej: 1,3,5) o vacío=BLANCO: ");
        String sel = sc.nextLine().trim();

        List<String> opciones;
        boolean blanco=false, nulo=false;
        if(sel.isBlank()){ opciones = List.of(); blanco=true; }
        else{
            try{
                Set<Integer> idxs = Arrays.stream(sel.split(","))
                        .map(String::trim).filter(s->!s.isEmpty()).map(Integer::parseInt)
                        .collect(Collectors.toCollection(LinkedHashSet::new));
                opciones = idxs.stream().map(i->lista.get(i-1).getId()).toList();
            }catch(Exception e){
                System.out.println("Selección inválida → voto NULO"); opciones=List.of(); nulo=true;
            }
        }

        Voto voto = new Voto(eleccionJNI.getId(), token, opciones, nulo, blanco);

        // Persistimos vía Proxy (controla token)
        votoProxy.registrarVoto(token, voto);

        // Intentamos registrar en la Elección (valida reglas)
        boolean ok = eleccionJNI.emitirVoto(voto);
        eventos.notifyAllObservers("Voto " + (ok?"ACEPTADO":"RECHAZADO") + " en " + m.getNombre());

        System.out.println(ok? "✔ Voto registrado." : "✖ Rechazado por reglas (edad/JNI o max opciones).");
    }

    private static void verParcial(){
        System.out.println(eleccionJNI.resumenResultados());
        if(eleccionSegundaVuelta!=null){
            System.out.println("SEGUNDA VUELTA abierta → " + eleccionSegundaVuelta.resumenResultados());
        }
    }

    private static void cerrarYActa(){
        // Cierra 1ra vuelta y genera acta
        eleccionJNI.setEstado(new Cerrada());
        var r = eleccionJNI.contar();
        System.out.println(">> Cierre de elección: " + eleccionJNI.getEstado().nombre());
        System.out.println(eleccionJNI.resumenResultados());

        String acta = new ReporteFacade().generarActaFinal(eleccionJNI);
        System.out.println("Acta generada: " + acta);

        // ¿Requiere 2da vuelta?
        if(r.requiereSegundaVuelta()){
            Ministerio m = eleccionJNI.getMinisterio();
            eleccionSegundaVuelta = EleccionFactory.crear("Segunda", eleccionJNI.getId()+"-2V", m);
            eleccionSegundaVuelta.setRegla(new ReglaCompuesta()
                    .agregar(new ValidacionMaxN())
                    .agregar(new ValidacionBlancoNulo())
                    .agregar(new ValidacionEdadJNI()));
            eleccionSegundaVuelta.setEstrategiaConteo(new ConteoNormal());
            eleccionSegundaVuelta.setEstado(new Activa());
            System.out.println(">> Se habilitó SEGUNDA VUELTA para " + m.getNombre() + ". Use opción 3 para votar nuevamente (id de elección cambia internamente).");
        }
    }

    private static String elegirMinisterio(Scanner sc){
        List<Ministerio> list = new ArrayList<>(ministerios.values());
        System.out.println("Elija ministerio:");
        for (int i=0;i<list.size();i++){
            System.out.printf("  %d) %s\n", i+1, list.get(i));
        }
        System.out.print("Opción: "); int idx = Integer.parseInt(sc.nextLine().trim());
        return list.get(idx-1).getId();
    }
}
