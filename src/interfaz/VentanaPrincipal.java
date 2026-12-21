package interfaz;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import modelo.CMF;
import modelo.Consulta;
import modelo.Enfermera;
import modelo.HistoriaClinica;
import modelo.HojaDeCargo;
import modelo.Medico;
import modelo.Paciente;
import modelo.RegistroAtencion;
import modelo.Sexo;

public class VentanaPrincipal extends JFrame {

  private final CMF cmf = new CMF();
  private final HojaDeCargo hoja = new HojaDeCargo(LocalDate.now());

  private final JTextField txtNumeroCMF = Estilo.campo(10);
  private final JTextField txtPoliclinico = Estilo.campo(15);
  private final JTextField txtDirector = Estilo.campo(15);
  private final JLabel lblMedico = Estilo.valor("Sin asignar");
  private final JLabel lblEnfermera = Estilo.valor("Sin asignar");
  private final JButton btnGuardarCMF = Estilo.botonPrimario("Guardar CMF");
  private boolean cmfGuardado = false;

  private final JTextField txtHistoria = Estilo.campo(10);
  private final JTextField txtNombre = Estilo.campo(15);
  private final JTextField txtApellidos = Estilo.campo(15);
  private final JTextField txtEdad = Estilo.campo(5);
  private final JComboBox<Sexo> cmbSexo = Estilo.combo(Sexo.values());
  private final JCheckBox chkVacunado = Estilo.check("Vacunado");
  private final JCheckBox chkEmbarazada = Estilo.check("Embarazada");
  private final JTextField txtCitologia = Estilo.campo(10);
  private JLabel lblEmbarazo;
  private JLabel lblCitologia;
  private final JTextField txtEnfermedad = Estilo.campo(15);
  private final DefaultListModel<String> modeloEnfermedades = new DefaultListModel<String>();
  private final DefaultTableModel modeloPacientes =
      new DefaultTableModel(new Object[] {"Historia", "Nombre", "Edad", "Riesgo"}, 0);

  private final JComboBox<Paciente> cmbPacienteConsulta = Estilo.combo();
  private final JTextField txtFechaConsulta = Estilo.campo(10);
  private final JTextField txtDiagnostico = Estilo.campo(15);
  private final JTextField txtTratamiento = Estilo.campo(15);
  private final JCheckBox chkRemitido = Estilo.check("Remitido a especialidad");
  private final JTextField txtIndicacion = Estilo.campo(15);
  private final DefaultListModel<String> modeloIndicaciones = new DefaultListModel<String>();

  private final JComboBox<Paciente> cmbPacienteRegistro = Estilo.combo();
  private final JTextField txtDiagnosticoRegistro = Estilo.campo(15);
  private final DefaultTableModel modeloRegistros =
      new DefaultTableModel(new Object[] {"Fecha", "Paciente", "Diagnostico"}, 0);
  private final DefaultTableModel modeloConsultas =
      new DefaultTableModel(
          new Object[] {"Fecha", "Paciente", "Diagnostico", "Tratamiento", "Remitido"}, 0);

  public VentanaPrincipal() {
    super("Consultorio - CMF");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(1060, 780);
    setMinimumSize(new Dimension(900, 640));
    setLocationRelativeTo(null);

    JTabbedPane pestanas = new JTabbedPane();
    Estilo.estilizarPestanas(pestanas);
    pestanas.addTab("CMF", crearPanelCMF());
    pestanas.addTab("Pacientes", crearPanelPacientes());
    pestanas.addTab("Consultas", crearPanelConsultas());
    pestanas.addTab("Hoja de cargo", crearPanelHojaDeCargo());

    JPanel raiz = new JPanel(new BorderLayout());
    raiz.setBackground(Estilo.FONDO);
    JButton btnDemo = Estilo.botonSecundario("Cargar datos de ejemplo");
    btnDemo.addActionListener(e -> cargarDatosEjemplo());
    raiz.add(
        Estilo.cabecera(
            "Consultorio CMF", "Gestion de pacientes, consultas y hoja de cargo", btnDemo),
        BorderLayout.NORTH);

    JPanel centro = new JPanel(new BorderLayout());
    centro.setOpaque(false);
    centro.setBorder(BorderFactory.createEmptyBorder(14, 18, 18, 18));
    centro.add(pestanas, BorderLayout.CENTER);
    raiz.add(centro, BorderLayout.CENTER);

    setContentPane(raiz);
  }

  private JPanel crearPanelCMF() {
    Estilo.Formulario formulario = Estilo.formulario("Datos del CMF");
    agregarCampo(formulario, "Numero CMF:", txtNumeroCMF);
    agregarCampo(formulario, "Policlinico:", txtPoliclinico);
    agregarCampo(formulario, "Director:", txtDirector);

    JButton btnMedico = Estilo.botonSecundario("Agregar medico");
    btnMedico.addActionListener(e -> agregarMedico());
    JButton btnEnfermera = Estilo.botonSecundario("Agregar enfermera");
    btnEnfermera.addActionListener(e -> agregarEnfermera());

    Estilo.Formulario personal = Estilo.formulario("Personal");
    agregarCampo(personal, "Medico:", lblMedico);
    agregarCampo(personal, "Enfermera:", lblEnfermera);
    personal.agregarDos(btnMedico, btnEnfermera);

    JPanel contenido = new JPanel(new BorderLayout(0, 14));
    contenido.setOpaque(false);
    contenido.add(formulario, BorderLayout.NORTH);
    contenido.add(personal, BorderLayout.CENTER);

    btnGuardarCMF.addActionListener(e -> guardarCMF());

    JPanel panel = new JPanel(new BorderLayout(0, 14));
    panel.setOpaque(false);
    panel.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
    panel.add(contenido, BorderLayout.NORTH);
    panel.add(Estilo.accionesDerecha(btnGuardarCMF), BorderLayout.SOUTH);
    return panel;
  }

  private JPanel crearPanelPacientes() {
    Estilo.Formulario formulario = Estilo.formulario("Datos del paciente");
    agregarCampo(formulario, "Numero historia:", txtHistoria);
    agregarCampo(formulario, "Nombre:", txtNombre);
    agregarCampo(formulario, "Apellidos:", txtApellidos);
    agregarCampo(formulario, "Edad:", txtEdad);
    agregarCampo(formulario, "Sexo:", cmbSexo);
    agregarCampo(formulario, "Vacunacion:", chkVacunado);
    lblEmbarazo = agregarCampo(formulario, "Embarazo:", chkEmbarazada);
    lblCitologia = agregarCampo(formulario, "Ultima citologia (aaaa-mm-dd):", txtCitologia);

    JButton agregarEnfermedad = Estilo.botonPequeno("Agregar");
    agregarEnfermedad.addActionListener(e -> agregarEnfermedad());
    JPanel filaEnfermedad = new JPanel(new BorderLayout(8, 0));
    filaEnfermedad.setOpaque(false);
    filaEnfermedad.add(txtEnfermedad, BorderLayout.CENTER);
    filaEnfermedad.add(agregarEnfermedad, BorderLayout.EAST);
    agregarCampo(formulario, "Enfermedad cronica:", filaEnfermedad);

    JPanel listaCard = Estilo.tarjeta(new BorderLayout(0, 8));
    listaCard.add(Estilo.tituloSeccion("Enfermedades registradas"), BorderLayout.NORTH);
    JList<String> listaEnfermedades = Estilo.lista(modeloEnfermedades);
    listaCard.add(Estilo.scroll(listaEnfermedades), BorderLayout.CENTER);

    JButton guardar = Estilo.botonPrimario("Guardar paciente");
    guardar.addActionListener(e -> guardarPaciente());

    JPanel izquierda = new JPanel(new BorderLayout(0, 12));
    izquierda.setOpaque(false);
    izquierda.add(formulario, BorderLayout.NORTH);
    izquierda.add(listaCard, BorderLayout.CENTER);
    izquierda.add(Estilo.accionesDerecha(guardar), BorderLayout.SOUTH);

    JTable tabla = new JTable(modeloPacientes);
    Estilo.estilizarTabla(tabla);
    JPanel tablaCard = Estilo.tarjeta(new BorderLayout(0, 8));
    tablaCard.add(Estilo.tituloSeccion("Pacientes registrados"), BorderLayout.NORTH);
    tablaCard.add(Estilo.scroll(tabla), BorderLayout.CENTER);

    JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, izquierda, tablaCard);
    Estilo.estilizarSplit(split);
    split.setDividerLocation(480);

    JPanel panel = new JPanel(new BorderLayout());
    panel.setOpaque(false);
    panel.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
    panel.add(split, BorderLayout.CENTER);

    cmbSexo.addActionListener(e -> actualizarCamposSexo());
    actualizarCamposSexo();
    return panel;
  }

  private void actualizarCamposSexo() {
    boolean femenino = cmbSexo.getSelectedItem() == Sexo.FEMENINO;
    chkEmbarazada.setEnabled(femenino);
    txtCitologia.setEnabled(femenino);
    lblEmbarazo.setForeground(femenino ? Estilo.TEXTO : Estilo.TEXTO_DESHABILITADO);
    lblCitologia.setForeground(femenino ? Estilo.TEXTO : Estilo.TEXTO_DESHABILITADO);
    if (!femenino) {
      chkEmbarazada.setSelected(false);
      txtCitologia.setText("");
    }
  }

  private JPanel crearPanelConsultas() {
    Estilo.Formulario formulario = Estilo.formulario("Nueva consulta");
    agregarCampo(formulario, "Paciente:", cmbPacienteConsulta);
    agregarCampo(formulario, "Fecha (aaaa-mm-dd):", txtFechaConsulta);
    agregarCampo(formulario, "Diagnostico:", txtDiagnostico);
    agregarCampo(formulario, "Tratamiento:", txtTratamiento);
    agregarCampo(formulario, "Remision:", chkRemitido);

    JButton agregarIndicacion = Estilo.botonPequeno("Agregar");
    agregarIndicacion.addActionListener(e -> agregarIndicacion());
    JPanel filaIndicacion = new JPanel(new BorderLayout(8, 0));
    filaIndicacion.setOpaque(false);
    filaIndicacion.add(txtIndicacion, BorderLayout.CENTER);
    filaIndicacion.add(agregarIndicacion, BorderLayout.EAST);
    agregarCampo(formulario, "Indicacion complementaria:", filaIndicacion);

    JPanel indicacionesCard = Estilo.tarjeta(new BorderLayout(0, 8));
    indicacionesCard.add(Estilo.tituloSeccion("Indicaciones complementarias"), BorderLayout.NORTH);
    JList<String> listaIndicaciones = Estilo.lista(modeloIndicaciones);
    indicacionesCard.add(Estilo.scroll(listaIndicaciones), BorderLayout.CENTER);

    JButton guardar = Estilo.botonPrimario("Guardar consulta");
    guardar.addActionListener(e -> guardarConsulta());

    JPanel izquierda = new JPanel(new BorderLayout(0, 12));
    izquierda.setOpaque(false);
    izquierda.add(formulario, BorderLayout.NORTH);
    izquierda.add(indicacionesCard, BorderLayout.CENTER);
    izquierda.add(Estilo.accionesDerecha(guardar), BorderLayout.SOUTH);

    JTable tabla = new JTable(modeloConsultas);
    Estilo.estilizarTabla(tabla);
    JPanel tablaCard = Estilo.tarjeta(new BorderLayout(0, 8));
    tablaCard.add(Estilo.tituloSeccion("Consultas registradas"), BorderLayout.NORTH);
    tablaCard.add(Estilo.scroll(tabla), BorderLayout.CENTER);

    JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, izquierda, tablaCard);
    Estilo.estilizarSplit(split);
    split.setDividerLocation(480);

    JPanel panel = new JPanel(new BorderLayout());
    panel.setOpaque(false);
    panel.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
    panel.add(split, BorderLayout.CENTER);
    return panel;
  }

  private JPanel crearPanelHojaDeCargo() {
    Estilo.Formulario formulario = Estilo.formulario("Registro de atencion");
    agregarCampo(formulario, "Paciente:", cmbPacienteRegistro);
    agregarCampo(formulario, "Diagnostico:", txtDiagnosticoRegistro);

    JTable tabla = new JTable(modeloRegistros);
    Estilo.estilizarTabla(tabla);
    JPanel tablaCard = Estilo.tarjeta(new BorderLayout(0, 8));
    tablaCard.add(Estilo.tituloSeccion("Registros del dia"), BorderLayout.NORTH);
    tablaCard.add(Estilo.scroll(tabla), BorderLayout.CENTER);

    JButton agregar = Estilo.botonPrimario("Agregar a hoja de cargo");
    agregar.addActionListener(e -> agregarRegistro());

    JPanel panel = new JPanel(new BorderLayout(0, 14));
    panel.setOpaque(false);
    panel.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
    panel.add(formulario, BorderLayout.NORTH);
    panel.add(tablaCard, BorderLayout.CENTER);
    panel.add(Estilo.accionesDerecha(agregar), BorderLayout.SOUTH);
    return panel;
  }

  private JLabel agregarCampo(Estilo.Formulario panel, String etiqueta, JComponent componente) {
    return panel.agregar(etiqueta, componente);
  }

  private void guardarCMF() {
    String numeroTexto = txtNumeroCMF.getText().trim();
    String policlinico = txtPoliclinico.getText().trim();
    String director = txtDirector.getText().trim();

    String faltantes = "";
    if (numeroTexto.isEmpty()) {
      faltantes += "\n- Numero de CMF";
    }
    if (policlinico.isEmpty()) {
      faltantes += "\n- Policlinico";
    }
    if (director.isEmpty()) {
      faltantes += "\n- Director";
    }
    if (cmf.getMedico() == null) {
      faltantes += "\n- Medico";
    }
    if (cmf.getEnfermera() == null) {
      faltantes += "\n- Enfermera";
    }
    if (!faltantes.isEmpty()) {
      JOptionPane.showMessageDialog(
          this,
          "Faltan datos obligatorios:" + faltantes,
          "Datos incompletos",
          JOptionPane.WARNING_MESSAGE);
      return;
    }

    try {
      cmf.setNumero(Integer.parseInt(numeroTexto));
      cmf.setNombrePoliclinico(policlinico);
      cmf.setNombreDirectorPoliclinico(director);
      if (cmfGuardado) {
        JOptionPane.showMessageDialog(this, "CMF actualizado correctamente.");
      } else {
        cmfGuardado = true;
        btnGuardarCMF.setText("Editar CMF");
        JOptionPane.showMessageDialog(this, "CMF guardado correctamente.");
      }
    } catch (NumberFormatException ex) {
      JOptionPane.showMessageDialog(
          this, "El numero de CMF debe ser un numero.", "Dato invalido", JOptionPane.ERROR_MESSAGE);
    }
  }

  private void agregarMedico() {
    JTextField nombre = Estilo.campo(15);
    JTextField apellidos = Estilo.campo(15);
    JTextField identidad = Estilo.campo(15);
    JTextField registro = Estilo.campo(15);
    JTextField fecha = Estilo.campo(10);

    Estilo.Formulario formulario = Estilo.formularioDialogo();
    agregarCampo(formulario, "Nombre:", nombre);
    agregarCampo(formulario, "Apellidos:", apellidos);
    agregarCampo(formulario, "Numero de identidad:", identidad);
    agregarCampo(formulario, "Numero registro medico:", registro);
    agregarCampo(formulario, "Fecha inscripcion CMF (aaaa-mm-dd):", fecha);

    if (!Estilo.confirmar(this, formulario, "Agregar medico", "Agregar")) {
      return;
    }
    if (nombre.getText().trim().isEmpty() || apellidos.getText().trim().isEmpty()) {
      JOptionPane.showMessageDialog(
          this,
          "Nombre y apellidos son obligatorios.",
          "Datos incompletos",
          JOptionPane.WARNING_MESSAGE);
      return;
    }
    try {
      Medico medico =
          new Medico(
              nombre.getText().trim(),
              apellidos.getText().trim(),
              identidad.getText().trim(),
              registro.getText().trim(),
              leerFecha(fecha.getText().trim()));
      cmf.setMedico(medico);
      lblMedico.setText(medico.getNombre() + " " + medico.getApellidos());
      lblMedico.setForeground(Estilo.PRIMARIO);
    } catch (DateTimeParseException ex) {
      JOptionPane.showMessageDialog(
          this, "Fecha invalida. Use aaaa-mm-dd.", "Dato invalido", JOptionPane.ERROR_MESSAGE);
    } catch (IllegalArgumentException ex) {
      JOptionPane.showMessageDialog(
          this, ex.getMessage(), "Dato invalido", JOptionPane.ERROR_MESSAGE);
    }
  }

  private void agregarEnfermera() {
    JTextField nombre = Estilo.campo(15);
    JTextField apellidos = Estilo.campo(15);
    JTextField identidad = Estilo.campo(15);
    JTextField anios = Estilo.campo(5);
    JTextField fecha = Estilo.campo(10);
    JCheckBox licenciatura = Estilo.check("Tiene licenciatura");

    Estilo.Formulario formulario = Estilo.formularioDialogo();
    agregarCampo(formulario, "Nombre:", nombre);
    agregarCampo(formulario, "Apellidos:", apellidos);
    agregarCampo(formulario, "Numero de identidad:", identidad);
    agregarCampo(formulario, "Anios de experiencia:", anios);
    agregarCampo(formulario, "Fecha inicio laboral (aaaa-mm-dd):", fecha);
    agregarCampo(formulario, "Licenciatura:", licenciatura);

    if (!Estilo.confirmar(this, formulario, "Agregar enfermera", "Agregar")) {
      return;
    }
    if (nombre.getText().trim().isEmpty() || apellidos.getText().trim().isEmpty()) {
      JOptionPane.showMessageDialog(
          this,
          "Nombre y apellidos son obligatorios.",
          "Datos incompletos",
          JOptionPane.WARNING_MESSAGE);
      return;
    }
    try {
      int experiencia =
          anios.getText().trim().isEmpty() ? 0 : Integer.parseInt(anios.getText().trim());
      Enfermera enfermera =
          new Enfermera(
              nombre.getText().trim(),
              apellidos.getText().trim(),
              identidad.getText().trim(),
              licenciatura.isSelected(),
              leerFecha(fecha.getText().trim()),
              experiencia);
      cmf.setEnfermera(enfermera);
      lblEnfermera.setText(enfermera.getNombre() + " " + enfermera.getApellidos());
      lblEnfermera.setForeground(Estilo.PRIMARIO);
    } catch (NumberFormatException ex) {
      JOptionPane.showMessageDialog(
          this,
          "Los anios de experiencia deben ser un numero.",
          "Dato invalido",
          JOptionPane.ERROR_MESSAGE);
    } catch (DateTimeParseException ex) {
      JOptionPane.showMessageDialog(
          this, "Fecha invalida. Use aaaa-mm-dd.", "Dato invalido", JOptionPane.ERROR_MESSAGE);
    } catch (IllegalArgumentException ex) {
      JOptionPane.showMessageDialog(
          this, ex.getMessage(), "Dato invalido", JOptionPane.ERROR_MESSAGE);
    }
  }

  private void agregarEnfermedad() {
    String enfermedad = txtEnfermedad.getText().trim();
    if (enfermedad.isEmpty()) {
      return;
    }
    modeloEnfermedades.addElement(enfermedad);
    txtEnfermedad.setText("");
  }

  private void guardarPaciente() {
    String historia = txtHistoria.getText().trim();
    String nombre = txtNombre.getText().trim();
    if (historia.isEmpty() || nombre.isEmpty()) {
      JOptionPane.showMessageDialog(
          this,
          "Numero de historia y nombre son obligatorios.",
          "Datos incompletos",
          JOptionPane.WARNING_MESSAGE);
      return;
    }
    try {
      int edad = Integer.parseInt(txtEdad.getText().trim());
      Paciente paciente =
          new Paciente(
              historia,
              nombre,
              txtApellidos.getText().trim(),
              edad,
              (Sexo) cmbSexo.getSelectedItem());
      paciente.setVacunacion(chkVacunado.isSelected());
      paciente.setEmbarazada(chkEmbarazada.isSelected());
      paciente.setFechaUltimaPruebaCitologica(leerFecha(txtCitologia.getText().trim()));
      for (int i = 0; i < modeloEnfermedades.size(); i++) {
        paciente.agregarEnfermedadCronica(modeloEnfermedades.get(i));
      }
      paciente.setHistoriaClinica(new HistoriaClinica(historia));

      cmf.agregarPaciente(paciente);
      modeloPacientes.addRow(
          new Object[] {
            historia,
            nombre + " " + paciente.getApellidos(),
            edad,
            paciente.estaEnRiesgo() ? "Si" : "No"
          });
      refrescarPacientes();
      limpiarPaciente();
      JOptionPane.showMessageDialog(this, "Paciente guardado correctamente.");
    } catch (NumberFormatException ex) {
      JOptionPane.showMessageDialog(
          this, "La edad debe ser un numero.", "Dato invalido", JOptionPane.ERROR_MESSAGE);
    } catch (DateTimeParseException ex) {
      JOptionPane.showMessageDialog(
          this, "Fecha invalida. Use aaaa-mm-dd.", "Dato invalido", JOptionPane.ERROR_MESSAGE);
    } catch (IllegalArgumentException ex) {
      JOptionPane.showMessageDialog(
          this, ex.getMessage(), "Dato invalido", JOptionPane.ERROR_MESSAGE);
    }
  }

  private void limpiarPaciente() {
    txtHistoria.setText("");
    txtNombre.setText("");
    txtApellidos.setText("");
    txtEdad.setText("");
    txtCitologia.setText("");
    txtEnfermedad.setText("");
    chkVacunado.setSelected(false);
    chkEmbarazada.setSelected(false);
    modeloEnfermedades.clear();
  }

  private void cargarDatosEjemplo() {
    if (cmfGuardado) {
      int opcion =
          JOptionPane.showConfirmDialog(
              this,
              "Esto reemplaza los datos actuales. Continuar?",
              "Cargar datos de ejemplo",
              JOptionPane.YES_NO_OPTION,
              JOptionPane.QUESTION_MESSAGE);
      if (opcion != JOptionPane.YES_OPTION) {
        return;
      }
    }

    cmf.getPacientes().clear();
    hoja.getRegistros().clear();
    modeloPacientes.setRowCount(0);
    modeloRegistros.setRowCount(0);
    modeloConsultas.setRowCount(0);

    LocalDate hoy = LocalDate.now();

    txtNumeroCMF.setText("1");
    txtPoliclinico.setText("Policlinico Central");
    txtDirector.setText("Dra. Ana Ramirez");
    cmf.setNumero(1);
    cmf.setNombrePoliclinico("Policlinico Central");
    cmf.setNombreDirectorPoliclinico("Dra. Ana Ramirez");

    Medico medico =
        new Medico("Carlos", "Perez", "85010112345", "RM-1024", hoy.minusYears(5));
    cmf.setMedico(medico);
    lblMedico.setText(medico.getNombre() + " " + medico.getApellidos());
    lblMedico.setForeground(Estilo.PRIMARIO);

    Enfermera enfermera =
        new Enfermera("Maria", "Gomez", "87020223456", true, hoy.minusYears(4), 6);
    cmf.setEnfermera(enfermera);
    lblEnfermera.setText(enfermera.getNombre() + " " + enfermera.getApellidos());
    lblEnfermera.setForeground(Estilo.PRIMARIO);

    Paciente paciente1 = new Paciente("HC-001", "Juan", "Lopez", 68, Sexo.MASCULINO);
    paciente1.setVacunacion(true);
    paciente1.agregarEnfermedadCronica("Hipertension");
    paciente1.setHistoriaClinica(new HistoriaClinica("HC-001"));

    Paciente paciente2 = new Paciente("HC-002", "Laura", "Diaz", 34, Sexo.FEMENINO);
    paciente2.setVacunacion(true);
    paciente2.setEmbarazada(true);
    paciente2.setFechaUltimaPruebaCitologica(hoy.minusYears(1));
    paciente2.setHistoriaClinica(new HistoriaClinica("HC-002"));

    Paciente paciente3 = new Paciente("HC-003", "Pedro", "Santos", 45, Sexo.MASCULINO);
    paciente3.setVacunacion(true);
    paciente3.setHistoriaClinica(new HistoriaClinica("HC-003"));

    agregarPacienteEjemplo(paciente1);
    agregarPacienteEjemplo(paciente2);
    agregarPacienteEjemplo(paciente3);

    Consulta consulta1 =
        new Consulta(hoy.minusDays(2), "Hipertension arterial", "Enalapril 10 mg");
    consulta1.agregarIndicacionComplementaria("Control de presion arterial");
    paciente1.getHistoriaClinica().agregarConsulta(consulta1);
    agregarConsultaTabla(consulta1, paciente1);

    Consulta consulta2 = new Consulta(hoy.minusDays(1), "Control prenatal", "Acido folico");
    consulta2.setRemitidoEspecialidad(true);
    paciente2.getHistoriaClinica().agregarConsulta(consulta2);
    agregarConsultaTabla(consulta2, paciente2);

    agregarRegistroEjemplo("Control de presion arterial", paciente1);
    agregarRegistroEjemplo("Control prenatal", paciente2);

    refrescarPacientes();

    cmfGuardado = true;
    btnGuardarCMF.setText("Editar CMF");
    JOptionPane.showMessageDialog(this, "Datos de ejemplo cargados.");
  }

  private void agregarPacienteEjemplo(Paciente paciente) {
    cmf.agregarPaciente(paciente);
    modeloPacientes.addRow(
        new Object[] {
          paciente.getNumeroHistoriaClinica(),
          paciente.getNombre() + " " + paciente.getApellidos(),
          paciente.getEdad(),
          paciente.estaEnRiesgo() ? "Si" : "No"
        });
  }

  private void agregarConsultaTabla(Consulta consulta, Paciente paciente) {
    modeloConsultas.addRow(
        new Object[] {
          consulta.getFecha(),
          paciente.getNombre() + " " + paciente.getApellidos(),
          consulta.getDiagnostico(),
          consulta.getTratamiento(),
          consulta.isRemitidoEspecialidad() ? "Si" : "No"
        });
  }

  private void agregarRegistroEjemplo(String diagnostico, Paciente paciente) {
    hoja.agregarRegistro(new RegistroAtencion(diagnostico, paciente));
    modeloRegistros.addRow(
        new Object[] {
          hoja.getFecha(), paciente.getNombre() + " " + paciente.getApellidos(), diagnostico
        });
  }

  private void refrescarPacientes() {
    cmbPacienteConsulta.removeAllItems();
    cmbPacienteRegistro.removeAllItems();
    for (Paciente paciente : cmf.getPacientes()) {
      cmbPacienteConsulta.addItem(paciente);
      cmbPacienteRegistro.addItem(paciente);
    }
  }

  private void agregarIndicacion() {
    String indicacion = txtIndicacion.getText().trim();
    if (indicacion.isEmpty()) {
      return;
    }
    modeloIndicaciones.addElement(indicacion);
    txtIndicacion.setText("");
  }

  private void guardarConsulta() {
    Paciente paciente = (Paciente) cmbPacienteConsulta.getSelectedItem();
    if (paciente == null) {
      JOptionPane.showMessageDialog(
          this, "Primero registre un paciente.", "Sin paciente", JOptionPane.WARNING_MESSAGE);
      return;
    }
    try {
      LocalDate fecha = leerFecha(txtFechaConsulta.getText().trim());
      if (fecha == null) {
        fecha = LocalDate.now();
      }
      Consulta consulta =
          new Consulta(fecha, txtDiagnostico.getText().trim(), txtTratamiento.getText().trim());
      consulta.setRemitidoEspecialidad(chkRemitido.isSelected());
      for (int i = 0; i < modeloIndicaciones.size(); i++) {
        consulta.agregarIndicacionComplementaria(modeloIndicaciones.get(i));
      }
      paciente.getHistoriaClinica().agregarConsulta(consulta);
      agregarConsultaTabla(consulta, paciente);

      modeloIndicaciones.clear();
      txtFechaConsulta.setText("");
      txtDiagnostico.setText("");
      txtTratamiento.setText("");
      chkRemitido.setSelected(false);
      JOptionPane.showMessageDialog(
          this, "Consulta guardada. Total: " + paciente.getHistoriaClinica().getConsultas().size());
    } catch (DateTimeParseException ex) {
      JOptionPane.showMessageDialog(
          this, "Fecha invalida. Use aaaa-mm-dd.", "Dato invalido", JOptionPane.ERROR_MESSAGE);
    } catch (IllegalArgumentException ex) {
      JOptionPane.showMessageDialog(
          this, ex.getMessage(), "Dato invalido", JOptionPane.ERROR_MESSAGE);
    }
  }

  private void agregarRegistro() {
    Paciente paciente = (Paciente) cmbPacienteRegistro.getSelectedItem();
    if (paciente == null) {
      JOptionPane.showMessageDialog(
          this, "Primero registre un paciente.", "Sin paciente", JOptionPane.WARNING_MESSAGE);
      return;
    }
    String diagnostico = txtDiagnosticoRegistro.getText().trim();
    hoja.agregarRegistro(new RegistroAtencion(diagnostico, paciente));
    modeloRegistros.addRow(
        new Object[] {
          hoja.getFecha(), paciente.getNombre() + " " + paciente.getApellidos(), diagnostico
        });
    txtDiagnosticoRegistro.setText("");
  }

  private LocalDate leerFecha(String texto) {
    if (texto.isEmpty()) {
      return null;
    }
    return LocalDate.parse(texto);
  }
}
