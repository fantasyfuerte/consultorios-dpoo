package interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListModel;
import javax.swing.UIManager;
import javax.swing.border.AbstractBorder;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.plaf.basic.BasicTabbedPaneUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

public final class Estilo {

  public static final Color PRIMARIO = new Color(0x146C94);
  public static final Color PRIMARIO_CLARO = new Color(0x19A7CE);
  public static final Color FONDO = new Color(0xF2F6F8);
  public static final Color TARJETA = Color.WHITE;
  public static final Color TEXTO = new Color(0x22333B);
  public static final Color TEXTO_SUAVE = new Color(0x5C6B73);
  public static final Color TEXTO_DESHABILITADO = new Color(0xAEB9BF);
  public static final Color BORDE = new Color(0xD7E0E5);
  public static final Color FILA_ALTERNA = new Color(0xF7FAFC);
  public static final Color SELECCION = new Color(0xD6EEF6);

  private static final String FAMILIA = familia();
  public static final Font FUENTE = new Font(FAMILIA, Font.PLAIN, 13);
  public static final Font FUENTE_NEGRITA = new Font(FAMILIA, Font.BOLD, 13);
  public static final Font FUENTE_SECCION = new Font(FAMILIA, Font.BOLD, 14);
  public static final Font FUENTE_TITULO = new Font(FAMILIA, Font.BOLD, 24);

  private Estilo() {}

  public static void aplicarTema() {
    try {
      UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
    } catch (Exception ex) {
      try {
        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
      } catch (Exception ignorada) {
      }
    }

    UIManager.put("control", FONDO);
    UIManager.put("info", TARJETA);
    UIManager.put("nimbusBase", PRIMARIO);
    UIManager.put("nimbusBlueGrey", new Color(0xC9D6DC));
    UIManager.put("nimbusLightBackground", TARJETA);
    UIManager.put("nimbusSelectionBackground", PRIMARIO);
    UIManager.put("nimbusSelectedText", Color.WHITE);
    UIManager.put("nimbusFocus", PRIMARIO_CLARO);
    UIManager.put("nimbusBorder", BORDE);
    UIManager.put("text", TEXTO);

    UIManager.put("Label.foreground", TEXTO);
    UIManager.put("CheckBox.foreground", TEXTO);
    UIManager.put("RadioButton.foreground", TEXTO);
    UIManager.put("Table.background", TARJETA);
    UIManager.put("Table.foreground", TEXTO);
    UIManager.put("Table.selectionBackground", SELECCION);
    UIManager.put("Table.selectionForeground", TEXTO);
    UIManager.put("Table.gridColor", BORDE);
    UIManager.put("TableHeader.background", PRIMARIO);
    UIManager.put("TableHeader.foreground", Color.WHITE);
    UIManager.put("TabbedPane.background", FONDO);
    UIManager.put("TabbedPane.foreground", TEXTO);
    UIManager.put("TabbedPane.selected", TARJETA);
    UIManager.put("TabbedPane.contentAreaColor", TARJETA);
    UIManager.put("TabbedPane.tabAreaBackground", FONDO);
    UIManager.put("TabbedPane.unselectedBackground", FONDO);

    String[] clavesFuente = {
      "Label.font",
      "Button.font",
      "ToggleButton.font",
      "RadioButton.font",
      "CheckBox.font",
      "ComboBox.font",
      "List.font",
      "MenuBar.font",
      "MenuItem.font",
      "Menu.font",
      "PopupMenu.font",
      "OptionPane.font",
      "OptionPane.messageFont",
      "OptionPane.buttonFont",
      "Panel.font",
      "ProgressBar.font",
      "ScrollPane.font",
      "Viewport.font",
      "TabbedPane.font",
      "Table.font",
      "TableHeader.font",
      "TextField.font",
      "PasswordField.font",
      "TextArea.font",
      "TextPane.font",
      "TitledBorder.font",
      "ToolBar.font",
      "ToolTip.font",
      "Tree.font"
    };
    for (String clave : clavesFuente) {
      UIManager.put(clave, FUENTE);
    }
  }

  public static JPanel cabecera(String titulo, String subtitulo) {
    return cabecera(titulo, subtitulo, null);
  }

  public static JPanel cabecera(String titulo, String subtitulo, JComponent accion) {
    JPanel panel =
        new JPanel(new BorderLayout()) {
          private static final long serialVersionUID = 1L;

          @Override
          protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g2.setPaint(new GradientPaint(0, 0, PRIMARIO, getWidth(), 0, PRIMARIO_CLARO));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
          }
        };
    panel.setOpaque(false);
    panel.setBorder(new EmptyBorder(20, 26, 20, 26));

    JPanel textos = new JPanel();
    textos.setOpaque(false);
    textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
    JLabel lblTitulo = new JLabel(titulo);
    lblTitulo.setFont(FUENTE_TITULO);
    lblTitulo.setForeground(Color.WHITE);
    JLabel lblSubtitulo = new JLabel(subtitulo);
    lblSubtitulo.setFont(FUENTE);
    lblSubtitulo.setForeground(new Color(0xE3F4F9));
    textos.add(lblTitulo);
    textos.add(Box.createVerticalStrut(3));
    textos.add(lblSubtitulo);
    panel.add(textos, BorderLayout.WEST);

    JLabel lblFecha = new JLabel(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
    lblFecha.setFont(FUENTE_NEGRITA);
    lblFecha.setForeground(Color.WHITE);
    if (accion == null) {
      panel.add(lblFecha, BorderLayout.EAST);
    } else {
      JPanel derecha = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
      derecha.setOpaque(false);
      derecha.add(lblFecha);
      derecha.add(accion);
      panel.add(derecha, BorderLayout.EAST);
    }
    return panel;
  }

  public static Formulario formulario(String titulo) {
    return new Formulario(titulo);
  }

  public static Formulario formularioDialogo() {
    return new Formulario();
  }

  public static class Formulario extends JPanel {

    private static final long serialVersionUID = 1L;

    private int fila;

    public Formulario(String titulo) {
      super(new GridBagLayout());
      setBackground(TARJETA);
      TitledBorder borde =
          BorderFactory.createTitledBorder(new LineBorder(BORDE, 1, true), "  " + titulo + "  ");
      borde.setTitleFont(FUENTE_SECCION);
      borde.setTitleColor(PRIMARIO);
      setBorder(new CompoundBorder(borde, new EmptyBorder(12, 14, 14, 14)));
    }

    public Formulario() {
      super(new GridBagLayout());
      setOpaque(false);
    }

    public JLabel agregar(String etiqueta, JComponent componente) {
      GridBagConstraints c = new GridBagConstraints();
      c.gridy = fila;
      c.gridx = 0;
      c.anchor = GridBagConstraints.WEST;
      c.insets = new Insets(3, 0, 3, 12);
      JLabel label = etiqueta(etiqueta);
      add(label, c);

      c.gridx = 1;
      c.weightx = 1;
      c.fill = GridBagConstraints.HORIZONTAL;
      c.insets = new Insets(3, 0, 3, 0);
      add(componente, c);
      fila++;
      return label;
    }

    public void agregarAnchoCompleto(JComponent componente) {
      GridBagConstraints c = new GridBagConstraints();
      c.gridy = fila;
      c.gridx = 0;
      c.gridwidth = 2;
      c.weightx = 1;
      c.fill = GridBagConstraints.HORIZONTAL;
      c.insets = new Insets(8, 0, 0, 0);
      add(componente, c);
      fila++;
    }

    public void agregarDos(JComponent izquierdo, JComponent derecho) {
      JPanel panel = new JPanel(new GridLayout(1, 2, 8, 0));
      panel.setOpaque(false);
      panel.add(izquierdo);
      panel.add(derecho);
      agregarAnchoCompleto(panel);
    }
  }

  public static JPanel tarjeta(java.awt.LayoutManager layout) {
    JPanel panel = new JPanel(layout);
    panel.setBackground(TARJETA);
    panel.setBorder(
        new CompoundBorder(new LineBorder(BORDE, 1, true), new EmptyBorder(12, 14, 14, 14)));
    return panel;
  }

  public static JLabel etiqueta(String texto) {
    JLabel label = new JLabel(texto);
    label.setFont(FUENTE);
    label.setForeground(TEXTO);
    return label;
  }

  public static JLabel valor(String texto) {
    JLabel label = new JLabel(texto);
    label.setFont(FUENTE_NEGRITA);
    label.setForeground(TEXTO_SUAVE);
    return label;
  }

  public static JLabel tituloSeccion(String texto) {
    JLabel label = new JLabel(texto);
    label.setFont(FUENTE_SECCION);
    label.setForeground(PRIMARIO);
    return label;
  }

  public static JTextField campo(int columnas) {
    final JTextField campo = new JTextField(columnas);
    campo.setFont(FUENTE);
    campo.setForeground(TEXTO);
    campo.setBackground(TARJETA);
    campo.setCaretColor(PRIMARIO);
    campo.setBorder(new BordeCampo());
    campo.addFocusListener(
        new FocusAdapter() {
          @Override
          public void focusGained(FocusEvent e) {
            campo.repaint();
          }

          @Override
          public void focusLost(FocusEvent e) {
            campo.repaint();
          }
        });
    return campo;
  }

  public static JCheckBox check(String texto) {
    JCheckBox check = new JCheckBox(texto);
    check.setFont(FUENTE);
    check.setForeground(TEXTO);
    check.setOpaque(false);
    check.setFocusPainted(false);
    return check;
  }

  public static <T> JComboBox<T> combo() {
    JComboBox<T> combo = new JComboBox<T>();
    combo.setFont(FUENTE);
    combo.setForeground(TEXTO);
    combo.setBackground(TARJETA);
    return combo;
  }

  public static <T> JComboBox<T> combo(T[] items) {
    JComboBox<T> combo = new JComboBox<T>(items);
    combo.setFont(FUENTE);
    combo.setForeground(TEXTO);
    combo.setBackground(TARJETA);
    return combo;
  }

  public static <T> JList<T> lista(ListModel<T> modelo) {
    JList<T> lista = new JList<T>(modelo);
    lista.setFont(FUENTE);
    lista.setBackground(TARJETA);
    lista.setForeground(TEXTO);
    lista.setSelectionBackground(SELECCION);
    lista.setSelectionForeground(TEXTO);
    lista.setFixedCellHeight(27);
    lista.setBorder(new EmptyBorder(2, 4, 2, 4));
    return lista;
  }

  public static JScrollPane scroll(JComponent componente) {
    JScrollPane scroll = new JScrollPane(componente);
    scroll.setBorder(new LineBorder(BORDE, 1, true));
    scroll.getViewport().setBackground(TARJETA);
    scroll.setBackground(TARJETA);
    return scroll;
  }

  public static void estilizarTabla(JTable tabla) {
    tabla.setFont(FUENTE);
    tabla.setForeground(TEXTO);
    tabla.setBackground(TARJETA);
    tabla.setRowHeight(30);
    tabla.setShowVerticalLines(false);
    tabla.setShowHorizontalLines(true);
    tabla.setGridColor(new Color(0xEDF2F4));
    tabla.setIntercellSpacing(new Dimension(0, 1));
    tabla.setSelectionBackground(SELECCION);
    tabla.setSelectionForeground(TEXTO);
    tabla.setFillsViewportHeight(true);

    JTableHeader encabezado = tabla.getTableHeader();
    encabezado.setReorderingAllowed(false);
    encabezado.setPreferredSize(new Dimension(0, 34));
    encabezado.setDefaultRenderer(
        new DefaultTableCellRenderer() {
          private static final long serialVersionUID = 1L;

          @Override
          public Component getTableCellRendererComponent(
              JTable table,
              Object value,
              boolean isSelected,
              boolean hasFocus,
              int row,
              int column) {
            JLabel label =
                (JLabel)
                    super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);
            label.setOpaque(true);
            label.setBackground(PRIMARIO);
            label.setForeground(Color.WHITE);
            label.setFont(FUENTE_NEGRITA);
            label.setBorder(new EmptyBorder(0, 10, 0, 10));
            return label;
          }
        });

    tabla.setDefaultRenderer(
        Object.class,
        new DefaultTableCellRenderer() {
          private static final long serialVersionUID = 1L;

          @Override
          public Component getTableCellRendererComponent(
              JTable table,
              Object value,
              boolean isSelected,
              boolean hasFocus,
              int row,
              int column) {
            Component componente =
                super.getTableCellRendererComponent(
                    table, value, isSelected, hasFocus, row, column);
            if (!isSelected) {
              componente.setBackground(row % 2 == 0 ? TARJETA : FILA_ALTERNA);
            }
            ((JLabel) componente).setBorder(new EmptyBorder(0, 10, 0, 10));
            return componente;
          }
        });
  }

  public static void estilizarSplit(JSplitPane split) {
    split.setBorder(null);
    split.setOpaque(false);
    split.setContinuousLayout(true);
    split.setDividerSize(10);
    split.setBackground(FONDO);
  }

  public static void estilizarPestanas(JTabbedPane pestanas) {
    pestanas.setOpaque(true);
    pestanas.setFont(FUENTE_NEGRITA);
    pestanas.setBackground(FONDO);
    pestanas.setForeground(TEXTO);
    pestanas.setUI(new PestanaUI());
  }

  public static JButton botonPrimario(String texto) {
    return new Boton(
        texto,
        PRIMARIO,
        Color.WHITE,
        PRIMARIO.darker(),
        null,
        FUENTE_NEGRITA,
        new Insets(10, 20, 10, 20));
  }

  public static JButton botonSecundario(String texto) {
    return new Boton(
        texto,
        TARJETA,
        PRIMARIO,
        new Color(0xE1F2F7),
        BORDE,
        FUENTE_NEGRITA,
        new Insets(9, 16, 9, 16));
  }

  public static JButton botonPequeno(String texto) {
    return new Boton(
        texto, TARJETA, PRIMARIO, new Color(0xE1F2F7), BORDE, FUENTE, new Insets(7, 12, 7, 12));
  }

  public static JPanel accionesDerecha(JButton boton) {
    JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
    panel.setOpaque(false);
    panel.add(boton);
    return panel;
  }

  public static boolean confirmar(
      Component padre, JPanel formulario, String titulo, String textoAceptar) {
    final JButton cancelar = botonSecundario("Cancelar");
    final JButton aceptar = botonPrimario(textoAceptar);
    Object[] opciones = {cancelar, aceptar};

    final JOptionPane panel =
        new JOptionPane(
            formulario,
            JOptionPane.PLAIN_MESSAGE,
            JOptionPane.DEFAULT_OPTION,
            null,
            opciones,
            aceptar);
    final JDialog dialogo = panel.createDialog(padre, titulo);

    cancelar.addActionListener(
        e -> {
          panel.setValue(Integer.valueOf(0));
          dialogo.dispose();
        });
    aceptar.addActionListener(
        e -> {
          panel.setValue(Integer.valueOf(1));
          dialogo.dispose();
        });

    dialogo.setVisible(true);
    dialogo.dispose();

    Object valor = panel.getValue();
    return valor instanceof Integer && ((Integer) valor).intValue() == 1;
  }

  private static String familia() {
    String sistema = System.getProperty("os.name", "").toLowerCase();
    if (sistema.contains("mac")) {
      return "Helvetica Neue";
    }
    if (sistema.contains("win")) {
      return "Segoe UI";
    }
    return "SansSerif";
  }

  private static class PestanaUI extends BasicTabbedPaneUI {

    private static final long serialVersionUID = 1L;

    @Override
    protected void installDefaults() {
      super.installDefaults();
      tabAreaInsets = new Insets(4, 6, 6, 6);
      tabInsets = new Insets(8, 18, 8, 18);
      selectedTabPadInsets = new Insets(0, 0, 0, 0);
    }

    @Override
    protected int calculateTabHeight(int tabPlacement, int tabIndex, int fontHeight) {
      return fontHeight + 20;
    }

    @Override
    protected void paintTabBackground(
        Graphics g,
        int tabPlacement,
        int tabIndex,
        int x,
        int y,
        int w,
        int h,
        boolean isSelected) {
      Graphics2D g2 = (Graphics2D) g.create();
      g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      g2.setColor(isSelected ? PRIMARIO : new Color(0xE4EDF2));
      g2.fillRoundRect(x + 2, y + 3, w - 4, h - 4, 14, 14);
      g2.dispose();
    }

    @Override
    protected void paintTabBorder(
        Graphics g,
        int tabPlacement,
        int tabIndex,
        int x,
        int y,
        int w,
        int h,
        boolean isSelected) {
      // Sin borde: el fondo redondeado hace el trabajo.
    }

    @Override
    protected void paintFocusIndicator(
        Graphics g,
        int tabPlacement,
        Rectangle[] rects,
        int tabIndex,
        Rectangle iconRect,
        Rectangle textRect,
        boolean isSelected) {
      // Sin anillo de foco.
    }

    @Override
    protected void paintContentBorder(Graphics g, int tabPlacement, int selectedIndex) {
      // Sin borde de contenido.
    }

    @Override
    protected void paintText(
        Graphics g,
        int tabPlacement,
        Font font,
        FontMetrics metrics,
        int tabIndex,
        String title,
        Rectangle textRect,
        boolean isSelected) {
      g.setFont(font);
      g.setColor(isSelected ? Color.WHITE : TEXTO_SUAVE);
      g.drawString(title, textRect.x, textRect.y + metrics.getAscent());
    }
  }

  private static class Boton extends JButton {

    private static final long serialVersionUID = 1L;

    private final Color fondo;
    private final Color fondoHover;
    private final Color borde;
    private boolean sobreBoton;

    Boton(
        String texto,
        Color fondo,
        Color textoColor,
        Color fondoHover,
        Color borde,
        Font fuente,
        Insets margen) {
      super(texto);
      this.fondo = fondo;
      this.fondoHover = fondoHover;
      this.borde = borde;
      setFont(fuente);
      setForeground(textoColor);
      setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
      setContentAreaFilled(false);
      setFocusPainted(false);
      setBorderPainted(false);
      setOpaque(false);
      setBorder(new EmptyBorder(margen));
      addMouseListener(
          new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
              sobreBoton = true;
              repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
              sobreBoton = false;
              repaint();
            }
          });
    }

    @Override
    protected void paintComponent(Graphics g) {
      Graphics2D g2 = (Graphics2D) g.create();
      g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      Color relleno = isEnabled() ? (sobreBoton ? fondoHover : fondo) : new Color(0xCFD8DC);
      g2.setColor(relleno);
      g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
      if (borde != null) {
        g2.setColor(borde);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 14, 14);
      }
      g2.dispose();
      super.paintComponent(g);
    }
  }

  private static class BordeCampo extends AbstractBorder {

    private static final long serialVersionUID = 1L;

    @Override
    public Insets getBorderInsets(Component c) {
      return new Insets(7, 10, 7, 10);
    }

    @Override
    public Insets getBorderInsets(Component c, Insets insets) {
      insets.set(7, 10, 7, 10);
      return insets;
    }

    @Override
    public boolean isBorderOpaque() {
      return false;
    }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
      Graphics2D g2 = (Graphics2D) g.create();
      g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      g2.setColor(c.hasFocus() ? PRIMARIO_CLARO : BORDE);
      g2.drawRoundRect(x, y, width - 1, height - 1, 10, 10);
      g2.dispose();
    }
  }
}
