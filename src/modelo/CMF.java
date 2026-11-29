package modelo;

import java.util.ArrayList;

public class CMF {

  private int numero;
  private String nombrePoliclinico;
  private String nombreDirectorPoliclinico;

  private Medico medico;
  private Enfermera enfermera;
  private ArrayList<Paciente> pacientes;

  public CMF() {
    this.pacientes = new ArrayList<Paciente>();
  }

  public int getNumero() {
    return numero;
  }

  public String getNombrePoliclinico() {
    return nombrePoliclinico;
  }

  public String getNombreDirectorPoliclinico() {
    return nombreDirectorPoliclinico;
  }

  public Medico getMedico() {
    return medico;
  }

  public Enfermera getEnfermera() {
    return enfermera;
  }

  public ArrayList<Paciente> getPacientes() {
    return pacientes;
  }

  public void setNumero(int numero) {
    this.numero = numero;
  }

  public void setNombrePoliclinico(String nombrePoliclinico) {
    this.nombrePoliclinico = nombrePoliclinico;
  }

  public void setNombreDirectorPoliclinico(String nombreDirectorPoliclinico) {
    this.nombreDirectorPoliclinico = nombreDirectorPoliclinico;
  }

  public void setMedico(Medico medico) {
    this.medico = medico;
  }

  public void setEnfermera(Enfermera enfermera) {
    this.enfermera = enfermera;
  }

  public void agregarPaciente(Paciente paciente) {
    this.pacientes.add(paciente);
  }
}
