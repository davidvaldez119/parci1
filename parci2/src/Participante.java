public class Participante extends Asistente {

  private String direccion;
  private Character sexo;

  public Participante(String nombre, String correoElectronico, String direccion, Character sexo) {
    super(nombre, correoElectronico);
    this.direccion = direccion;
    this.sexo = sexo;
  }

  @Override
  public String getNombre() {
    // TODO Auto-generated method stub
    return super.getNombre();
  }

  @Override
  public String getCorreoElectronico() {
    // TODO Auto-generated method stub
    return super.getCorreoElectronico();
  }

  public String getDireccion() {
    return direccion;
  }

  @Override
  public void setCorreoElectronico(String correoElectronico) {
    // TODO Auto-generated method stub
    super.setCorreoElectronico(correoElectronico);
  }

  @Override
  public void setNombre(String nombre) {
    // TODO Auto-generated method stub
    super.setNombre(nombre);
  }

  public void setDireccion(String direccion) {
    this.direccion = direccion;
  }

  public void setSexo(Character sexo) {
    this.sexo = sexo;
  }

  public Character getSexo() {
    return sexo;
  }
}
