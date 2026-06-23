import java.util.*;
import java.util.ArrayList;

public class GestorDeAsitentes {

  private List<Asistente> lista;

  public GestorDeAsitentes() {
    this.lista = new ArrayList<>();
  }

  public void ingresa1Asistente(Asistente a) {
    this.lista.add(a);
  }

  public void Elimina1Asistente(Asistente a) {
    this.lista.remove(a);
  }

  public boolean AsistenteTaonoTa(Asistente a) {
    if (this.lista.contains(a)) {
      return true;
    } else {
      return false;
    }
  }

}
