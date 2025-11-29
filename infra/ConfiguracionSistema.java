package Sistema_Votos.infra;

import java.util.HashMap;
import java.util.Map;

public class ConfiguracionSistema {
    private static ConfiguracionSistema instance;
    private String horaCierre = "21:00";
    private final Map<String,Integer> maxPorMinisterio = new HashMap<>();
    private boolean modoMixto = true;

    private ConfiguracionSistema(){
        maxPorMinisterio.put("JNI", 5);
        maxPorMinisterio.put("ECONOMOS", 6);
    }

    public static synchronized ConfiguracionSistema getInstance(){
        if(instance==null) instance=new ConfiguracionSistema();
        return instance;
    }

    public int getMax(String ministerio){
        return maxPorMinisterio.getOrDefault(ministerio, 1); 
    }

    public String getHoraCierre(){
        return horaCierre;
    }
    
    public boolean isModoMixto(){
        return modoMixto;
    }
}
