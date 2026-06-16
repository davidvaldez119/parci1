import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class GestionPandemia {

  private Map<Integer, Participante> mapa;

  public GestionPandemia() {
    this.mapa = new HashMap<Integer, Participante>();

  }

  public void carga1Humano(Humano h) {
    this.mapa.put(h.getId(), h);
  }

  public void carga1Infectado(Infectado i) {
    this.mapa.put(i.getId(), i);
  }

  public void eliminar1Humano(Humano h) {
    if (this.mapa.containsKey(h.getId())) {
      this.mapa.remove(h.getId());
    } else {
      System.out.println("no existe el humano a eliminar");
    }
  }

  public boolean agregar(Participante atacante) {
    if (this.mapa.containsKey(atacante.getId())) {
      return false;
    } else {
      this.mapa.put(atacante.getId(), atacante);
      return true;
    }
  }

  public boolean eliminarParticipante(Integer id) {
    if (this.mapa.containsKey(id)) {
      this.mapa.remove(id);
      return true;
    } else {
      return false;
    }
  }

  public Participante buscarParticipante(Integer id) {

    if (this.mapa.containsKey(id)) {
      return this.mapa.get(id);
    } else {

      System.out.println("no esta");
      return null;
    }
  }

  public void listar1() {
    for (Map.Entry<Integer, Participante> entry : this.mapa.entrySet()) {
      System.out.println(entry.getKey() + "," + entry.getValue());
    }
  }

  public String listar(){
    StringBuilder sb=new StringBuilder();
    for(Map.Entry<Integer,Participante> entry:this.mapa.entrySet()){
      sb.append(entry.getValue().getId()).append(" , ");
      sb.append(entry.getValue().getNombre()).append(" , ");

    }
    String respuesta=sb.toString();
    return respuesta;
  }

  public int contarParticipantesPorTipoInfectado() {
    int cont = 0;
    for (Map.Entry<Integer, Participante> entry : this.mapa.entrySet()) {
      if (entry.getValue() instanceof Infectado) {
        cont++;
      }
    }
    return cont;
  }
}
