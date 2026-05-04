import java.util.HashMap;
import java.util.Map;

public class GerenciadorTexturas {
    private static Map<String, TexturaInimigo> dados = new HashMap<>();

    public static TexturaInimigo getTextura(String tipo){
        if(!dados.containsKey(tipo)){
            dados.put(tipo, new TexturaInimigo("Textura carregada [50MB]"));
        }

        return dados.get(tipo);
    }
}
