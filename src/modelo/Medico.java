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
    this.fechaInscripcionCMF = fechaInscripcionCMF;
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
    this.fechaInscripcionCMF = fechaInscripcionCMF;
  }
}
