package view;

import controller.Controller;
import model.Task;
import model.RepositoryException;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class TareaView extends JFrame {

    private Controller c;
    private Task tarea;
    private int eleccion;

    private JTextField txtTitulo;
    private JTextField txtFecha;
    private JTextArea txtContenido;
    private JSpinner spPrioridad;
    private JSpinner spDuracion;

    private JButton btnModificar;
    private JButton btnEliminar;
    private JButton btnMarcar;
    private JButton btnVolver;

    public TareaView(Controller controller, Task tarea, int eleccion) throws RepositoryException {
        this.c=controller;
        this.tarea = tarea;
        this.eleccion = eleccion;
        initUI();
        setVisible(true);
    }

    private void initUI() {
        setTitle("Gestion de Tarea");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    
        // --- Datos de la tarea ---
        JPanel datosPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        datosPanel.add(new JLabel("Titulo:"));
        txtTitulo = new JTextField(tarea.getTitle());
        datosPanel.add(txtTitulo);
    
        datosPanel.add(new JLabel("Fecha (AAAA-MM-DD):"));
        txtFecha = new JTextField(tarea.getDate().toString());
        datosPanel.add(txtFecha);
    
        datosPanel.add(new JLabel("Contenido:"));
        txtContenido = new JTextArea(tarea.getContent(), 3, 20);
        txtContenido.setLineWrap(true);
        txtContenido.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(txtContenido);
        datosPanel.add(scroll);
    
        datosPanel.add(new JLabel("Prioridad (1-5):"));
        spPrioridad = new JSpinner(new SpinnerNumberModel(tarea.getPriority(), 1, 5, 1));
        datosPanel.add(spPrioridad);
    
        datosPanel.add(new JLabel("Duracion (minutos):"));
        spDuracion = new JSpinner(new SpinnerNumberModel(tarea.getEstimatedDuration(), 1, 10000, 10));
        datosPanel.add(spDuracion);
    
        // --- Scroll para los datos (por si crece mucho) ---
        JScrollPane datosScroll = new JScrollPane(datosPanel);
        panel.add(datosScroll, BorderLayout.CENTER);
    
        // --- Botones ---
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
    
        btnMarcar = new JButton("Marcar como " + c.getContrario(tarea));
        botones.add(btnMarcar);
    
        btnModificar = new JButton("Modificar");
        botones.add(btnModificar);
    
        btnEliminar = new JButton("Eliminar");
        botones.add(btnEliminar);
    
        btnVolver = new JButton("Volver");
        botones.add(btnVolver);
    
        panel.add(botones, BorderLayout.SOUTH);
    
        add(panel);
    
        initListeners();
    }
    
    private void initListeners() {
        btnMarcar.addActionListener(e -> {
            try {
                JOptionPane.showMessageDialog(this, "Tarea marcada como " + c.getContrario(tarea));
                c.cambiarCompletado(eleccion, tarea);
                tarea = c.getTareaPorIdentificador(eleccion);
                btnMarcar.setText("Marcar como " + c.getContrario(tarea));
            } catch (RepositoryException ex) {
                JOptionPane.showMessageDialog(this, "Error al cambiar estado: " + ex.getMessage());
            }
        });
    
        btnModificar.addActionListener(e -> modificarTarea());
    
        btnEliminar.addActionListener(e -> {
            try {
                c.eliminarTarea(eleccion);
                JOptionPane.showMessageDialog(this, "Tarea eliminada.");
                dispose();
            } catch (RepositoryException ex) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + ex.getMessage());
            }
        });
    
        btnVolver.addActionListener(e -> dispose());
    }
    

    private void modificarTarea() {
        try {
            String titulo = txtTitulo.getText();
            LocalDate fecha = LocalDate.parse(txtFecha.getText());
            String contenido = txtContenido.getText();
            int prioridad = (int) spPrioridad.getValue();
            int duracion = (int) spDuracion.getValue();

            Task nuevaTarea = new Task(titulo, fecha, contenido, prioridad, duracion, c.isCompleted(tarea));
            c.modificarTarea(eleccion, nuevaTarea);

            JOptionPane.showMessageDialog(this, "Tarea modificada.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al modificar tarea: " + e.getMessage());
        }
    }
}

