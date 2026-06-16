public class Humano extends Participante {
  private Integer edad;
  private Fraccion fraccion;

  public Humano(Integer id, String nombre, Integer edad, Fraccion fraccion) {
    super(id, nombre);
    this.edad = edad;
    this.fraccion = fraccion;
  }

  public Integer getEdad() {
    return edad;
  }

  public Fraccion getFraccion() {
    return fraccion;
  }

  @Override
  public void setId(Integer id) {
    // TODO Auto-generated method stub
    super.setId(id);

  }

  @Override
  public void setNombre(String nombre) {
    // TODO Auto-generated method stub
    super.setNombre(nombre);
  }

  public void setEdad(Integer edad) {
    this.edad = edad;
  }

  public void setFraccion(Fraccion fraccion) {
    this.fraccion = fraccion;
  }

}
