public class Patrocinadores extends Asistente {

  private String producto;

  public Patrocinadores(String nombre, String correoElectronico, String producto) {
    super(nombre, correoElectronico);
    this.producto = producto;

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
  public String getNombre() {
    // TODO Auto-generated method stub
    return super.getNombre();
  }

  @Override
  public void setNombre(String nombre) {
    // TODO Auto-generated method stub
    super.setNombre(nombre);
  }

  public String getProducto() {
    return producto;
  }

  public void setProducto(String producto) {
    this.producto = producto;
  }
}
