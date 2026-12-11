package modelo;

public abstract class Empleado {

  private String nombre;
  private String apellidos;
  private String numeroIdentidad;

  public Empleado() {}

  public Empleado(String nombre, String apellidos, String numeroIdentidad) {
    setNombre(nombre);
    this.apellidos = apellidos;
    setNumeroIdentidad(numeroIdentidad);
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
    if (nombre == null || nombre.trim().isEmpty()) {
      throw new IllegalArgumentException("El nombre es obligatorio.");
    }
    this.nombre = nombre.trim();
  }

  public void setApellidos(String apellidos) {
    this.apellidos = apellidos;
  }

  public void setNumeroIdentidad(String numeroIdentidad) {
    String valor = numeroIdentidad == null ? null : numeroIdentidad.trim();
    if (valor == null || !valor.matches("\\d{11}")) {
      throw new IllegalArgumentException(
          "El numero de identidad debe tener 11 digitos.");
    }
    this.numeroIdentidad = valor;
  }
}
