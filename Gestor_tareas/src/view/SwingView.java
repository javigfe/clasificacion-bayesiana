package view;

import javax.swing.*;
import java.awt.*;

import controller.Controller;
import model.RepositoryException;

public class SwingView extends JFrame {
    protected Controller c;
    
    private JButton btnRepoBin;
    private JButton btnRepoNotion;
    private JTextField txtApiKey;
    private JTextField txtDbId;

    public SwingView() {
        setTitle("Gestor de Tareas - Seleccion de Repositorio");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel repoPanel = new JPanel();
        repoPanel.setLayout(new GridLayout(3, 2, 5, 5));

        txtApiKey = new JTextField(10);
        txtDbId = new JTextField(10);
        btnRepoBin = new JButton("Usar BinaryRepo");
        btnRepoNotion = new JButton("Usar NotionRepo");

        repoPanel.add(new JLabel("API Key:"));
        repoPanel.add(txtApiKey);
        repoPanel.add(new JLabel("DB ID:"));
        repoPanel.add(txtDbId);
        repoPanel.add(btnRepoBin);
        repoPanel.add(btnRepoNotion);

        add(repoPanel);

        inicializarBotones();
    }

    // === Listeners ===
    private void inicializarBotones() {
        btnRepoBin.addActionListener(e -> {
            try {
                c.setRepoBin();
            } catch (RepositoryException e1) {
                e1.printStackTrace();
            }
        });
        btnRepoNotion.addActionListener(e -> c.setRepoNotion());
    }

    // === Getters ===
    public String getApiKey() { return txtApiKey.getText(); }
    public String getDbId() { return txtDbId.getText(); }

    public void setController(Controller c) {
        this.c = c;
    }
}



