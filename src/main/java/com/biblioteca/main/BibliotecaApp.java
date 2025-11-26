package com.biblioteca.main;

import com.biblioteca.services.BibliotecaService;
import com.biblioteca.services.BibliotecaServiceImpl;

import javax.swing.*;
import java.awt.*;

public class BibliotecaApp extends JFrame {

    private final BibliotecaService service;

    public BibliotecaApp() {
        this.service = new BibliotecaServiceImpl();
        initUI();
    }

    private void initUI() {
        setTitle("Gestión de Biblioteca");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Autores", new AutorPanel(service));
        tabbedPane.addTab("Libros", new LibroPanel(service));
        tabbedPane.addTab("Préstamos", new PrestamoPanel(service));

        add(tabbedPane);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Set system look and feel
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new BibliotecaApp().setVisible(true);
        });
    }
}
