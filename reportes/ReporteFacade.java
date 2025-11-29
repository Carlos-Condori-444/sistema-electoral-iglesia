package Sistema_Votos.reportes;

import Sistema_Votos.dominio.Eleccion;

public class ReporteFacade {
    private final PDFService pdf = new PDFService();
    private final FirmaDigital firma = new FirmaDigital();
    private final AuditoriaLog log = new AuditoriaLog();
    public String generarActaFinal(Eleccion e){
        String archivo = pdf.crearPDF(e.resumenResultados());
        String firmado = firma.firmar(archivo);
        log.registrar("Acta generada y firmada: " + firmado);
        return firmado;
    }
}
