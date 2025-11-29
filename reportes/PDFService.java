package Sistema_Votos.reportes;

public class PDFService {
    
    public String crearPDF(String contenido){
        return "acta_" + System.currentTimeMillis() + ".pdf";
    }
}
