package Sistema_Votos.servicio;

import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import Sistema_Votos.dominio.Voto;

public class VotoService implements IVotoService {

    private final List<Voto> store = new ArrayList<>();
    private final Path out = Paths.get("out","votos.json");

    @Override
    public void registrarVoto(String ballotToken, Voto voto) {
        store.add(voto); persistir();
    }
    
    public List<Voto> getAll(){
        return store; 
    }

    private void persistir(){
        try{
            Files.createDirectories(out.getParent());
            try(FileWriter fw = new FileWriter(out.toFile(), false)){
                fw.write("[\n");

                for(int i=0;i<store.size();i++){
                    Voto v = store.get(i);
                    String json = String.format(
                      "  {\"eleccion\":\"%s\",\"token\":\"%s\",\"opciones\":%s,\"blanco\":%b,\"nulo\":%b,\"ts\":\"%s\"}",
                      v.getIdEleccion(), v.getBallotToken(), v.getOpciones().toString(), v.esBlanco(), v.esNulo(), v.getTimestamp().toString()
                    );

                    fw.write(json);
                    if(i<store.size()-1) fw.write(",\n");
                }
                fw.write("\n]\n");
            }
        }catch(Exception e){ 
            throw new RuntimeException("Error persistiendo votos", e);
        }
    }
}
