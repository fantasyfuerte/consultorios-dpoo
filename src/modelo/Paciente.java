package modelo;

import java.time.LocalDate;
import java.util.ArrayList;

public class Paciente {

  private String numeroHistoriaClinica;
  private String nombre;
  private String apellidos;
  private int edad;
  private ArrayList<String> enfermedadesCronicas = new ArrayList<String>();
  private boolean vacunacion;
  private Boolean embarazada;
  private LocalDate fechaUltimaPruebaCitologica;
  private Sexo sexo;

  private HistoriaClinica historiaClinica;

  public Paciente(
      String numeroHistoriaClinica, String nombre, String apellidos, int edad, Sexo sexo) {
    this.numeroHistoriaClinica = numeroHistoriaClinica;
    setNombre(nombre);
    this.apellidos = apellidos;
    setEdad(edad);
    this.sexo = sexo;
  }

  public boolean estaEnRiesgo() {
    if (edad >= 60) {
      return true;
    }
    if (!enfermedadesCronicas.isEmpty()) {
      return true;
    }
    if (Boolean.TRUE.equals(embarazada)) {
      return true;
    }
    if (sexo == Sexo.FEMENINO) {
      if (fechaUltimaPruebaCitologica == null) {
        return true;
      }
      if (fechaUltimaPruebaCitologica.plusYears(3).isBefore(LocalDate.now())) {
        return true;
      }
    }
    return !vacunacion;
  }

  public String getNumeroHistoriaClinica() {
    return numeroHistoriaClinica;
  }

  public String getNombre() {
    return nombre;
  }

  public String getApellidos() {
    return apellidos;
  }

  public int getEdad() {
    return edad;
  }

  public ArrayList<String> getEnfermedadesCronicas() {
    return enfermedadesCronicas;
  }

  public boolean isVacunacion() {
    return vacunacion;
  }

  public Boolean getEmbarazada() {
    return embarazada;
  }

  public LocalDate getFechaUltimaPruebaCitologica() {
    return fechaUltimaPruebaCitologica;
  }

  public Sexo getSexo() {
    return sexo;
  }

  public HistoriaClinica getHistoriaClinica() {
    return historiaClinica;
  }

  public void setNumeroHistoriaClinica(String numeroHistoriaClinica) {
    this.numeroHistoriaClinica = numeroHistoriaClinica;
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

  public void setEdad(int edad) {
    if (edad < 0 || edad > 120) {
      throw new IllegalArgumentException("La edad debe estar entre 0 y 120 anios.");
    }
    this.edad = edad;
  }

  public void setVacunacion(boolean vacunacion) {
    this.vacunacion = vacunacion;
  }

  public void setEmbarazada(Boolean embarazada) {
    this.embarazada = embarazada;
  }

  public void setFechaUltimaPruebaCitologica(LocalDate fechaUltimaPruebaCitologica) {
    if (fechaUltimaPruebaCitologica != null
        && fechaUltimaPruebaCitologica.isAfter(LocalDate.now())) {
      throw new IllegalArgumentException(
          "La fecha de la ultima prueba citologica no puede ser futura.");
    }
    this.fechaUltimaPruebaCitologica = fechaUltimaPruebaCitologica;
  }

  public void setSexo(Sexo sexo) {
    this.sexo = sexo;
  }

  public void setHistoriaClinica(HistoriaClinica historiaClinica) {
    this.historiaClinica = historiaClinica;
  }

  public void agregarEnfermedadCronica(String enfermedad) {
    this.enfermedadesCronicas.add(enfermedad);
  }

  @Override
  public String toString() {
    String numero = historiaClinica == null ? "?" : historiaClinica.getNumero();
    return numero + "-" + nombre + " " + apellidos;
  }
}
