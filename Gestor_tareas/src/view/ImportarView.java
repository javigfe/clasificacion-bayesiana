package view;

import model.ExporterException;
import model.RepositoryException;
import controller.Controller;

import javax.swing.*;
import java.awt.*;

public class ImportarView extends JFrame {

    private Controller c;

    private JButton btnJson;
    private JButton btnCsv;
    private JButton btnVolver;

    public ImportarView(Controller c) {
        this.c = c;
        initUI();
    }

    private void initUI() {
        setTitle("Importar Tareas");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel lblTitulo = new JLabel("--- MENU IMPORTAR ---", SwingConstants.CENTER);
        panel.add(lblTitulo);

        btnJson = new JButton("Importar JSON");
        btnCsv = new JButton("Importar CSV");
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
                c.importarTareas();
                JOptionPane.showMessageDialog(this, "Importacion JSON realizada.");
            } catch (RepositoryException | ExporterException ex) {
                JOptionPane.showMessageDialog(this, "Error al importar: " + ex.getMessage());
            }
        });

        btnCsv.addActionListener(e -> {
            try {
                c.setExporter("csv");
                c.importarTareas();
                JOptionPane.showMessageDialog(this, "Importacion CSV realizada.");
            } catch (RepositoryException | ExporterException ex) {
                JOptionPane.showMessageDialog(this, "Error al importar: " + ex.getMessage());
            }
        });

        btnVolver.addActionListener(e -> {
            this.setVisible(false);
            new InteractiveView(c).setVisible(true);
            dispose();
        });
    }
}

