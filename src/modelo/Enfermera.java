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
    setFechaInicioLaboral(fechaInicioLaboral);
    setAniosExperiencia(aniosExperiencia);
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
    if (aniosExperiencia <= 0) {
      throw new IllegalArgumentException("Los anios de experiencia deben ser mayores que 0.");
    }
    this.aniosExperiencia = aniosExperiencia;
  }

  public void setFechaInicioLaboral(LocalDate fechaInicioLaboral) {
    if (fechaInicioLaboral == null) {
      throw new IllegalArgumentException("La fecha de inicio laboral es obligatoria.");
    }
    if (fechaInicioLaboral.isAfter(LocalDate.now())) {
      throw new IllegalArgumentException("La fecha de inicio laboral no puede ser futura.");
    }
    this.fechaInicioLaboral = fechaInicioLaboral;
  }
}
