package modelo;

import java.util.ArrayList;

public class HistoriaClinica {

  private String numero;
  private ArrayList<Consulta> consultas;
  private ArrayList<Analisis> analisis;

  public HistoriaClinica(String numero) {
    this.consultas = new ArrayList<Consulta>();
    this.analisis = new ArrayList<Analisis>();
    this.numero = numero;
  }

  public String getNumero() {
    return numero;
  }

  public ArrayList<Consulta> getConsultas() {
    return consultas;
  }

  public ArrayList<Analisis> getAnalisis() {
    return analisis;
  }

  public void setNumero(String numero) {
    this.numero = numero;
  }

  public void agregarConsulta(Consulta consulta) {
    this.consultas.add(consulta);
  }

  public void agregarAnalisis(Analisis analisis) {
    this.analisis.add(analisis);
  }
}
