import java.util.Date;

public class Evento {
  private String lugar;
  private String nombre;
  private String horario;
  private String organizadores;
  private Boolean inscripcion;
  private Double precio;
  private Integer capacidad;
  private Date fecha;
  private Tipo tipo;

  public Evento(String lugar, String nombre, String horario, String organizadores, Boolean inscripcion, Double precio,
      Integer capacidad, Date fecha, Tipo tipo) {
    this.lugar = lugar;
    this.nombre = nombre;
    this.horario = horario;
    this.organizadores = organizadores;
    this.inscripcion = inscripcion;
    this.precio = precio;
    this.capacidad = capacidad;
    this.fecha = fecha;
    this.tipo = tipo;

  }

  public void setLugar(String lugar) {
    this.lugar = lugar;
  }

  public String getLugar() {
    return lugar;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public String getNombre() {
    return nombre;
  }

  public void setHorario(String horario) {
    this.horario = horario;
  }

  public String getHorario() {
    return horario;
  }

  public void setOrganizadores(String organizadores) {
    this.organizadores = organizadores;
  }

  public String getOrganizadores() {
    return organizadores;
  }

  public void setInscripcion(Boolean inscripcion) {
    this.inscripcion = inscripcion;
  }

  public Boolean getInscripcion() {
    return inscripcion;
  }

  public void setPrecio(Double precio) {
    this.precio = precio;
  }

  public Double getPrecio() {
    return precio;
  }

  public void setCapacidad(Integer capacidad) {
    this.capacidad = capacidad;
  }

  public Integer getCapacidad() {
    return capacidad;
  }

  public void setFecha(Date fecha) {
    this.fecha = fecha;
  }

  public Date getFecha() {
    return fecha;
  }

  public void setTipo(Tipo tipo) {
    this.tipo = tipo;
  }

  public Tipo getTipo() {
    return tipo;
  }
}
