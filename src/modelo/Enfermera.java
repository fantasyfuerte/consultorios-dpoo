package modelo;

import java.time.LocalDate;

public class Enfermera extends Empleado {

  private boolean tieneLicenciatura;
  private LocalDate fechaInicioLaboral;
  private int aniosExperiencia;

  public Enfermera(
      String nombre,
      String apellidos,
      String numeroIdentidad,
      boolean tieneLicenciatura,
      LocalDate fechaInicioLaboral,
      int aniosExperiencia) {
    super(nombre, apellidos, numeroIdentidad);
    this.tieneLicenciatura = tieneLicenciatura;
    this.fechaInicioLaboral = fechaInicioLaboral;
    this.aniosExperiencia = aniosExperiencia;
  }

  public boolean isTieneLicenciatura() {
    return tieneLicenciatura;
  }

  public LocalDate getFechaInicioLaboral() {
    return fechaInicioLaboral;
  }

  public int getAniosExperiencia() {
    return aniosExperiencia;
  }

  public void setTieneLicenciatura(boolean tieneLicenciatura) {
    this.tieneLicenciatura = tieneLicenciatura;
  }

  public void setAniosExperiencia(int aniosExperiencia) {
    this.aniosExperiencia = aniosExperiencia;
  }

  public void setFechaInicioLaboral(LocalDate fechaInicioLaboral) {
    this.fechaInicioLaboral = fechaInicioLaboral;
  }
}
