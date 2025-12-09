package app;
import java.util.*;

public class Objeto {

    private Map<Integer, C1> mapa = new HashMap<>();

    public void incluir(Integer id, C1 c1) {
        mapa.put(id, c1);
    }

    public boolean alterar(Integer id, C1 novosDados) {
        if (!mapa.containsKey(id)) return false;
        mapa.put(id, novosDados);
        return true;
    }

    public boolean excluir(Integer id) {
        if (!mapa.containsKey(id)) return false;
        mapa.remove(id);
        return true;
    }

    public List<Map.Entry<Integer, C1>> listarOrdenado() {
        List<Map.Entry<Integer, C1>> lista = new ArrayList<>(mapa.entrySet());
        lista.sort(Comparator.comparing(e -> e.getValue().getNome()));
        return lista;
    }
}
