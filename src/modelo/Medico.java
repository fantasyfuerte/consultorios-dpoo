package modelo;

import java.time.LocalDate;

public class Medico extends Empleado {

  private String numeroRegistroMedico;
  private LocalDate fechaInscripcionCMF;

  public Medico(
      String nombre,
      String apellidos,
      String numeroIdentidad,
      String numeroRegistroMedico,
      LocalDate fechaInscripcionCMF) {
    super(nombre, apellidos, numeroIdentidad);
    this.numeroRegistroMedico = numeroRegistroMedico;
    setFechaInscripcionCMF(fechaInscripcionCMF);
  }

  public String getNumeroRegistroMedico() {
    return numeroRegistroMedico;
  }

  public LocalDate getFechaInscripcionCMF() {
    return fechaInscripcionCMF;
  }

  public void setNumeroRegistroMedico(String numeroRegistroMedico) {
    this.numeroRegistroMedico = numeroRegistroMedico;
  }

  public void setFechaInscripcionCMF(LocalDate fechaInscripcionCMF) {
    if (fechaInscripcionCMF == null) {
      throw new IllegalArgumentException("La fecha de inscripcion en el CMF es obligatoria.");
    }
    if (fechaInscripcionCMF.isAfter(LocalDate.now())) {
      throw new IllegalArgumentException(
          "La fecha de inscripcion en el CMF no puede ser futura.");
    }
    this.fechaInscripcionCMF = fechaInscripcionCMF;
  }
}
