package modelo;

import java.time.LocalDate;
import java.util.ArrayList;

public class HojaDeCargo {

  private LocalDate fecha;
  private ArrayList<RegistroAtencion> registros;

  public HojaDeCargo(LocalDate fecha) {
    this.registros = new ArrayList<RegistroAtencion>();
    setFecha(fecha);
  }

  public LocalDate getFecha() {
    return fecha;
  }

  public ArrayList<RegistroAtencion> getRegistros() {
    return registros;
  }

  public void setFecha(LocalDate fecha) {
    if (fecha == null) {
      throw new IllegalArgumentException("La fecha de la hoja de cargo es obligatoria.");
    }
    if (fecha.isAfter(LocalDate.now())) {
      throw new IllegalArgumentException("La fecha de la hoja de cargo no puede ser futura.");
    }
    this.fecha = fecha;
  }

  public void agregarRegistro(RegistroAtencion registro) {
    this.registros.add(registro);
  }
}
