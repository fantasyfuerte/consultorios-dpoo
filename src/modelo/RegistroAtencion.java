package modelo;

public class RegistroAtencion {

  private String diagnostico;
  private Paciente paciente;

  public RegistroAtencion(String diagnostico, Paciente paciente) {
    this.diagnostico = diagnostico;
    this.paciente = paciente;
  }

  public String getDiagnostico() {
    return diagnostico;
  }

  public Paciente getPaciente() {
    return paciente;
  }

  public void setDiagnostico(String diagnostico) {
    this.diagnostico = diagnostico;
  }

  public void setPaciente(Paciente paciente) {
    this.paciente = paciente;
  }
}
