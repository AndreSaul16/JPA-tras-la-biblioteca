package com.biblioteca.main;

import com.biblioteca.entidades.Libro;
import com.biblioteca.entidades.Prestamo;
import com.biblioteca.services.BibliotecaService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class PrestamoPanel extends JPanel {

    private final BibliotecaService service;
    private JComboBox<Libro> cmbLibro;
    private JTable table;
    private DefaultTableModel tableModel;

    public PrestamoPanel(BibliotecaService service) {
        this.service = service;
        setLayout(new BorderLayout());
        initUI();
        loadData();
    }

    private void initUI() {
        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Nuevo Préstamo"));

        formPanel.add(new JLabel("Libro:"));
        cmbLibro = new JComboBox<>();
        refreshLibrosCombo();
        formPanel.add(cmbLibro);

        JButton btnPrestar = new JButton("Prestar");
        btnPrestar.addActionListener(e -> realizarPrestamo());
        formPanel.add(btnPrestar);

        JButton btnDevolver = new JButton("Devolver Seleccionado");
        btnDevolver.addActionListener(e -> devolverPrestamo());
        formPanel.add(btnDevolver);

        add(formPanel, BorderLayout.NORTH);

        // Table Panel
        tableModel = new DefaultTableModel(new String[] { "ID", "Libro", "Fecha Inicio", "Fecha Fin", "Devuelto" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Refresh button
        JButton btnRefresh = new JButton("Actualizar Datos");
        btnRefresh.addActionListener(e -> {
            refreshLibrosCombo();
            loadData();
        });
        add(btnRefresh, BorderLayout.SOUTH);
    }

    private void refreshLibrosCombo() {
        cmbLibro.removeAllItems();
        List<Libro> libros = service.listarLibros();
        for (Libro libro : libros) {
            cmbLibro.addItem(libro);
        }
    }

    private void realizarPrestamo() {
        Libro libro = (Libro) cmbLibro.getSelectedItem();
        if (libro == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un libro", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Prestamo prestamo = new Prestamo(libro, LocalDate.now(), null);
        try {
            service.registrarPrestamo(prestamo);
            loadData();
            JOptionPane.showMessageDialog(this, "Préstamo registrado correctamente");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al prestar: " + e.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void devolverPrestamo() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un préstamo de la tabla", "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Long id = (Long) tableModel.getValueAt(selectedRow, 0);
        // In a real app, we would fetch by ID, but here we can iterate or just assume
        // the object is not fully loaded in table
        // Better to fetch from service/DAO or keep a list reference.
        // For simplicity, let's reload the list and find it.
        List<Prestamo> prestamos = service.listarPrestamos();
        Prestamo prestamo = prestamos.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);

        if (prestamo != null && !prestamo.isDevuelto()) {
            service.devolverPrestamo(prestamo);
            loadData();
            JOptionPane.showMessageDialog(this, "Libro devuelto correctamente");
        } else if (prestamo != null && prestamo.isDevuelto()) {
            JOptionPane.showMessageDialog(this, "Este préstamo ya fue devuelto", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<Prestamo> prestamos = service.listarPrestamos();
        for (Prestamo p : prestamos) {
            tableModel.addRow(new Object[] {
                    p.getId(),
                    p.getLibro().getTitulo(),
                    p.getFechaInicio(),
                    p.getFechaFin(),
                    p.isDevuelto() ? "Sí" : "No"
            });
        }
    }

    @Override
    public void setVisible(boolean aFlag) {
        super.setVisible(aFlag);
        if (aFlag) {
            refreshLibrosCombo();
            loadData();
        }
    }
}
