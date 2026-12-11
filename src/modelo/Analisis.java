package modelo;

import java.time.LocalDate;

public class Analisis {

  private String tipo;
  private LocalDate fecha;
  private String resultado;

  public Analisis(String tipo, LocalDate fecha, String resultado) {
    this.tipo = tipo;
    setFecha(fecha);
    this.resultado = resultado;
  }

  public String getTipo() {
    return tipo;
  }

  public LocalDate getFecha() {
    return fecha;
  }

  public String getResultado() {
    return resultado;
  }

  public void setTipo(String tipo) {
    this.tipo = tipo;
  }

  public void setFecha(LocalDate fecha) {
    if (fecha == null) {
      throw new IllegalArgumentException("La fecha del analisis es obligatoria.");
    }
    if (fecha.isAfter(LocalDate.now())) {
      throw new IllegalArgumentException("La fecha del analisis no puede ser futura.");
    }
    this.fecha = fecha;
  }

  public void setResultado(String resultado) {
    this.resultado = resultado;
  }
}
