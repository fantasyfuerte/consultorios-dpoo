package modelo;

public abstract class Empleado {

  private String nombre;
  private String apellidos;
  private String numeroIdentidad;

  public Empleado() {}

  public Empleado(String nombre, String apellidos, String numeroIdentidad) {
    this.nombre = nombre;
    this.apellidos = apellidos;
    this.numeroIdentidad = numeroIdentidad;
  }

  public String getNombre() {
    return nombre;
  }

  public String getApellidos() {
    return apellidos;
  }

  public String getNumeroIdentidad() {
    return numeroIdentidad;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public void setApellidos(String apellidos) {
    this.apellidos = apellidos;
  }

  public void setNumeroIdentidad(String numeroIdentidad) {
    this.numeroIdentidad = numeroIdentidad;
  }
}
