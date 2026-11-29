package interfaz;

import javax.swing.SwingUtilities;

public class Principal {

  public static void main(String[] args) {
    Estilo.aplicarTema();
    SwingUtilities.invokeLater(
        new Runnable() {
          @Override
          public void run() {
            new VentanaPrincipal().setVisible(true);
          }
        });
  }
}
