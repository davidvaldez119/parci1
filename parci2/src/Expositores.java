public class Expositores extends Asistente {

  public String tema;

  public Expositores(String nombre, String correoElectronico, String tema) {
    super(nombre, correoElectronico);
    this.tema = tema;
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

  public String getTema() {
    return tema;
  }

  public void setTema(String tema) {
    this.tema = tema;
  }
}
