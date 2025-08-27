package view;

import model.ExporterException;
import model.RepositoryException;
import controller.Controller;

import javax.swing.*;
import java.awt.*;

public class ExportarView extends JFrame {

    private Controller c;

    private JButton btnJson;
    private JButton btnCsv;
    private JButton btnVolver;

    public ExportarView(Controller c) {
        this.c = c;
        initUI();
    }

    private void initUI() {
        setTitle("Exportar Tareas");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel lblTitulo = new JLabel("--- MENU EXPORTAR ---", SwingConstants.CENTER);
        panel.add(lblTitulo);

        btnJson = new JButton("Exportar JSON");
        btnCsv = new JButton("Exportar CSV");
        btnVolver = new JButton("Volver");

        panel.add(btnJson);
        panel.add(btnCsv);
        panel.add(btnVolver);

        add(panel);

        initListeners();
    }

    private void initListeners() {
        btnJson.addActionListener(e -> {
            try {
                c.setExporter("json");
                c.exportarTareas();
                JOptionPane.showMessageDialog(this, "Exportacion JSON realizada.");
            } catch (RepositoryException | ExporterException ex) {
                JOptionPane.showMessageDialog(this, "Error al exportar: " + ex.getMessage());
            }
        });

        btnCsv.addActionListener(e -> {
            try {
                c.setExporter("csv");
                c.exportarTareas();
                JOptionPane.showMessageDialog(this, "Exportacion CSV realizada.");
            } catch (RepositoryException | ExporterException ex) {
                JOptionPane.showMessageDialog(this, "Error al exportar: " + ex.getMessage());
            }
        });

        btnVolver.addActionListener(e -> {
            this.setVisible(false);
            new InteractiveView(c).setVisible(true);
            dispose();
        });
    }
}

