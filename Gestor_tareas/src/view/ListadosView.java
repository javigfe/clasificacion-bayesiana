package view;

import controller.Controller;
import model.RepositoryException;
import model.Task;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class ListadosView extends JFrame {
    private Controller c;
    private JTextArea areaTareas;
    private JButton btnSinCompletar;
    private JButton btnHistorial;
    private JButton btnVolver;

    public ListadosView(Controller controller) {
        this.c = controller;

        setTitle("Menu de Listados");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());

        // Zona de botones
        JPanel botones = new JPanel(new FlowLayout());
        btnSinCompletar = new JButton("Tareas sin completar");
        btnHistorial = new JButton("Historial de todas las tareas");
        btnVolver = new JButton("Volver atras");

        botones.add(btnSinCompletar);
        botones.add(btnHistorial);
        botones.add(btnVolver);

        areaTareas = new JTextArea();
        areaTareas.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaTareas);

        panel.add(botones, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        setContentPane(panel);

        // Listeners
        btnSinCompletar.addActionListener(e -> {
            try {
                mostrarSinCompletar();
            } catch (RepositoryException ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        btnHistorial.addActionListener(e -> {
            try {
                mostrarHistorial();
            } catch (RepositoryException ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        btnVolver.addActionListener(e -> {
            this.setVisible(false);
            new InteractiveView(c).setVisible(true);
        });
    }

    private void mostrarSinCompletar() throws RepositoryException {
        StringBuilder sb = new StringBuilder("--- TAREAS SIN COMPLETAR ---\n");
        HashMap<Integer, Task> tareas = new HashMap<>(c.getTareasSinCompletar());
        for (int i = 5; i >= 1; i--) {
            for (Map.Entry<Integer, Task> entry : tareas.entrySet()) {
                Task value = entry.getValue();
                if (value.getPriority() == i) {
                    sb.append(String.format("%4s: %20s | %20s | Prioridad: %s\n",
                            entry.getKey(), value.getTitle(), value.getContent(), value.getPriority()));
                }
            }
        }
        areaTareas.setText(sb.toString());

        // Pedir selección
        String input = JOptionPane.showInputDialog(this, "Seleccione una tarea por ID:");
        if(input!=null){
        try {
                int eleccion = Integer.parseInt(input);
                if (tareas.containsKey(eleccion)) {
                    Task tarea = c.guardarEleccion(tareas, eleccion);
                    new TareaView(c, tarea, eleccion);
                } else{
                    JOptionPane.showMessageDialog(this,"Tarea no encontrada.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Debe ser un numero.");
            }}
    }

    private void mostrarHistorial() throws RepositoryException {
        StringBuilder sb = new StringBuilder("--- HISTORIAL DE TAREAS ---\n");
        HashMap<Integer, Task> tareas = c.getTareas();
        for (Map.Entry<Integer, Task> entry : tareas.entrySet()) {
            Task value = entry.getValue();
            sb.append(String.format("%4s: %20s | %20s | %10s | %10s\n",
                    entry.getKey(), value.getTitle(), value.getContent(), value.getDate(), c.getCompletado(value)));
        }
        areaTareas.setText(sb.toString());

        // Pedir selección
        String input = JOptionPane.showInputDialog(this, "Seleccione una tarea por ID:");
        if(input!=null){
        try {
                int eleccion = Integer.parseInt(input);
                if (tareas.containsKey(eleccion)) {
                    Task tarea = c.guardarEleccion(tareas, eleccion);
                    new TareaView(c, tarea, eleccion);
                } else{
                    JOptionPane.showMessageDialog(this,"Tarea no encontrada.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Debe ser un numero.");
            }
        }
    }
}

