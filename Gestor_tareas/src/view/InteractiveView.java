package view;

import model.Task;

import javax.swing.*;
import java.awt.*;


import controller.Controller;
import java.time.LocalDate;
import model.RepositoryException;

public class InteractiveView extends JFrame {
    private Controller c;

    private JButton btnAgregar;
    private JButton btnListados;
    private JButton btnImportar;
    private JButton btnExportar;
    private JButton btnSalir;

    public InteractiveView(Controller controller){

        this.c=controller;

        setTitle("Gestor de Tareas - Menu Principal");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(5, 1, 5, 5));

        btnAgregar = new JButton("1. Agregar tarea");
        btnListados = new JButton("2. Listados");
        btnImportar = new JButton("3. Importar tareas");
        btnExportar = new JButton("4. Exportar tareas");
        btnSalir = new JButton("5. Guardar y salir");

        menuPanel.add(btnAgregar);
        menuPanel.add(btnListados);
        menuPanel.add(btnImportar);
        menuPanel.add(btnExportar);
        menuPanel.add(btnSalir);

        add(menuPanel);

        btnAgregar.addActionListener(e -> {agregarTarea();});

        btnListados.addActionListener(e -> {
            this.setVisible(false);
            new ListadosView(c).setVisible(true);
        });

        btnExportar.addActionListener(e -> {
            this.setVisible(false);
            new ExportarView(c).setVisible(true);
        });

        btnImportar.addActionListener(e -> {
            this.setVisible(false);
            new ImportarView(c).setVisible(true);
        });

        btnSalir.addActionListener(e -> {
            c.salir();
            this.setVisible(false);
            c.getView().setVisible(true);
        });
    }

    private void agregarTarea() {
        try {
            if (c.getTareas().size() < 1000) {
                
                String titulo = JOptionPane.showInputDialog(this, "Titulo:");
                if (titulo.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "El titulo no puede estar vacio.");
                    return;
                }
    
                LocalDate fecha = null;
                boolean fechaValida = false;
                while (!fechaValida) {
                    String fechaString = JOptionPane.showInputDialog(this, "Fecha (AAAA-MM-DD):");
                    if (fechaString == null) return; // usuario canceló
                    try {
                        fecha = c.getDateFromString(fechaString);
                        fechaValida = true;
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(this, "Fecha invalida: " + e.getMessage());
                    }
                }
    
                String contenido = JOptionPane.showInputDialog(this, "Contenido:");
                if (contenido == null) return;
    
                int prioridad = 0;
                boolean prioridadValida = false;
                while (!prioridadValida) {
                    String prioridadStr = JOptionPane.showInputDialog(this, "Prioridad (1-5):");
                    if (prioridadStr == null) return;
                    try {
                        prioridad = Integer.parseInt(prioridadStr);
                        if (prioridad >= 1 && prioridad <= 5) {
                            prioridadValida = true;
                        } else {
                            JOptionPane.showMessageDialog(this, "Debe estar entre 1 y 5.");
                        }
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(this, "Debe ser un numero.");
                    }
                }
    
                int duracion = 0;
                boolean duracionValida = false;
                while (!duracionValida) {
                    String duracionStr = JOptionPane.showInputDialog(this, "Duracion estimada (minutos):");
                    if (duracionStr == null) return;
                    try {
                        duracion = Integer.parseInt(duracionStr);
                        duracionValida = true;
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(this, "Debe ser un numero.");
                    }
                }
    
                Task tarea = new Task(titulo, fecha, contenido, prioridad, duracion, false);
                c.anadirTarea(tarea);
    
                JOptionPane.showMessageDialog(this, "Tarea agregada correctamente");
    
            } else {
                JOptionPane.showMessageDialog(this, "Memoria llena. Mil tareas en memoria");
            }
        } catch (RepositoryException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al agregar la tarea: " + e.getMessage());
        }
    }
    
}
