public class Infectado extends Participante {

  private String origen;
  private Integer cantInf;

  public Infectado(Integer id, String nombre, String origen, Integer cantInf) {
    super(id, nombre);
    this.origen = origen;
    this.cantInf = cantInf;
  }

  public String getOrigen() {
    return origen;
  }

  public Integer getCantInf() {
    return cantInf;
  }

  public void setOrigen(String origen) {
    this.origen = origen;
  }

  public void setCantInf(Integer cantInf) {
    this.cantInf = cantInf;
  }

}
