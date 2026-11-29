package modelo;

import java.time.LocalDate;
import java.util.ArrayList;

public class Consulta {

  private LocalDate fecha;
  private String diagnostico;
  private String tratamiento;
  private ArrayList<String> indicacionesComplementarias;
  private boolean remitidoEspecialidad;

  public Consulta(LocalDate fecha, String diagnostico, String tratamiento) {
    this.indicacionesComplementarias = new ArrayList<String>();
    this.fecha = fecha;
    this.diagnostico = diagnostico;
    this.tratamiento = tratamiento;
  }

  public LocalDate getFecha() {
    return fecha;
  }

  public String getDiagnostico() {
    return diagnostico;
  }

  public String getTratamiento() {
    return tratamiento;
  }

  public ArrayList<String> getIndicacionesComplementarias() {
    return indicacionesComplementarias;
  }

  public boolean isRemitidoEspecialidad() {
    return remitidoEspecialidad;
  }

  public void setFecha(LocalDate fecha) {
    this.fecha = fecha;
  }

  public void setDiagnostico(String diagnostico) {
    this.diagnostico = diagnostico;
  }

  public void setTratamiento(String tratamiento) {
    this.tratamiento = tratamiento;
  }

  public void setRemitidoEspecialidad(boolean remitidoEspecialidad) {
    this.remitidoEspecialidad = remitidoEspecialidad;
  }

  public void agregarIndicacionComplementaria(String indicacion) {
    this.indicacionesComplementarias.add(indicacion);
  }
}
