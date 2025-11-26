package com.biblioteca.main;

import com.biblioteca.entidades.Autor;
import com.biblioteca.entidades.Libro;
import com.biblioteca.services.BibliotecaService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class LibroPanel extends JPanel {

    private final BibliotecaService service;
    private JTextField txtTitulo;
    private JTextField txtIsbn;
    private JTextField txtAnyo;
    private JComboBox<Autor> cmbAutor;
    private JTable table;
    private DefaultTableModel tableModel;

    public LibroPanel(BibliotecaService service) {
        this.service = service;
        setLayout(new BorderLayout());
        initUI();
        loadData();
    }

    private void initUI() {
        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Nuevo Libro"));

        formPanel.add(new JLabel("Título:"));
        txtTitulo = new JTextField();
        formPanel.add(txtTitulo);

        formPanel.add(new JLabel("ISBN:"));
        txtIsbn = new JTextField();
        formPanel.add(txtIsbn);

        formPanel.add(new JLabel("Año:"));
        txtAnyo = new JTextField();
        formPanel.add(txtAnyo);

        formPanel.add(new JLabel("Autor:"));
        cmbAutor = new JComboBox<>();
        refreshAutoresCombo();
        formPanel.add(cmbAutor);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.addActionListener(e -> guardarLibro());
        formPanel.add(btnGuardar);

        JButton btnRefresh = new JButton("Refrescar Autores");
        btnRefresh.addActionListener(e -> refreshAutoresCombo());
        formPanel.add(btnRefresh);

        add(formPanel, BorderLayout.NORTH);

        // Table Panel
        tableModel = new DefaultTableModel(new String[] { "ID", "Título", "ISBN", "Año", "Autor" }, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void refreshAutoresCombo() {
        cmbAutor.removeAllItems();
        List<Autor> autores = service.listarAutores();
        for (Autor autor : autores) {
            cmbAutor.addItem(autor);
        }
    }

    private void guardarLibro() {
        String titulo = txtTitulo.getText();
        String isbn = txtIsbn.getText();
        String anyoStr = txtAnyo.getText();
        Autor autor = (Autor) cmbAutor.getSelectedItem();

        if (titulo.isEmpty() || isbn.isEmpty() || autor == null) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos obligatorios", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Integer anyo = anyoStr.isEmpty() ? null : Integer.parseInt(anyoStr);
            Libro libro = new Libro(titulo, isbn, anyo, autor);
            service.registrarLibro(libro);

            txtTitulo.setText("");
            txtIsbn.setText("");
            txtAnyo.setText("");
            loadData();
            JOptionPane.showMessageDialog(this, "Libro registrado correctamente");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El año debe ser un número", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + e.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<Libro> libros = service.listarLibros();
        for (Libro libro : libros) {
            tableModel.addRow(new Object[] {
                    libro.getId(),
                    libro.getTitulo(),
                    libro.getIsbn(),
                    libro.getAnyo(),
                    libro.getAutor().getNombre()
            });
        }
    }

    @Override
    public void setVisible(boolean aFlag) {
        super.setVisible(aFlag);
        if (aFlag) {
            refreshAutoresCombo();
            loadData();
        }
    }
}
