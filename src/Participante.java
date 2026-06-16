public class Participante implements Atacar{
  private Integer id;
  private String nombre;

  public Participante(Integer id, String nombre) {
    this.id = id;
    this.nombre = nombre;

  }

  public Integer getId() {
    return id;
  }

  public String getNombre() {
    return nombre;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  @Override
  public void atacar() {
    System.out.println("esta al ataque");
  }
}
