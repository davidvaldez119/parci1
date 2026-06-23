import java.util.HashSet;
import java.util.Set;

public class ManejaEvento {

  private Set<Evento> hashSet;

  public ManejaEvento() {

    this.hashSet = new HashSet<>(); // con hashSet me aseguro que nada no va a quedar por duplicado
  }

  public void carga1Evento(Evento e) throws ExcepcionCampoFaltante {
    if (e.getCapacidad() == null || e.getFecha() == null || e.getPrecio() == null || e.getNombre() == null
        || e.getTipo() == null) {
      throw new ExcepcionCampoFaltante("falta llenar campos del evento");
    } else {
      this.hashSet.add(e);
    }
  }

  public void eliminar1Evento(Evento e) {
    this.hashSet.remove(e);
  }

  public void EventoDuplicado(Evento e) throws ExcepcionCampoFaltante, ExcepcionEventoDuplicado {

    if (this.hashSet.contains(e)) {
      // System.out.println("el evento ya esta cargado");
      throw new ExcepcionEventoDuplicado("el elemento esta cargado");

    } else {
      carga1Evento(e);
    }
  }

}
