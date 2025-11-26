package com.biblioteca.main;

import com.biblioteca.entidades.Autor;
import com.biblioteca.services.BibliotecaService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AutorPanel extends JPanel {

    private final BibliotecaService service;
    private JTextField txtNombre;
    private JTextField txtNacionalidad;
    private JTable table;
    private DefaultTableModel tableModel;

    public AutorPanel(BibliotecaService service) {
        this.service = service;
        setLayout(new BorderLayout());
        initUI();
        loadData();
    }

    private void initUI() {
        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Nuevo Autor"));

        formPanel.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        formPanel.add(txtNombre);

        formPanel.add(new JLabel("Nacionalidad:"));
        txtNacionalidad = new JTextField();
        formPanel.add(txtNacionalidad);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.addActionListener(e -> guardarAutor());
        formPanel.add(btnGuardar);

        add(formPanel, BorderLayout.NORTH);

        // Table Panel
        tableModel = new DefaultTableModel(new String[] { "ID", "Nombre", "Nacionalidad" }, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void guardarAutor() {
        String nombre = txtNombre.getText();
        String nacionalidad = txtNacionalidad.getText();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre es obligatorio", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Autor autor = new Autor(nombre, nacionalidad);
        try {
            service.registrarAutor(autor);
            txtNombre.setText("");
            txtNacionalidad.setText("");
            loadData();
            JOptionPane.showMessageDialog(this, "Autor registrado correctamente");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + e.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<Autor> autores = service.listarAutores();
        for (Autor autor : autores) {
            tableModel.addRow(new Object[] { autor.getId(), autor.getNombre(), autor.getNacionalidad() });
        }
    }
}
