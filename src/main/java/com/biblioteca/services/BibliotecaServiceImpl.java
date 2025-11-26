package com.biblioteca.services;

import com.biblioteca.dao.AutorDAO;
import com.biblioteca.dao.AutorDAOImpl;
import com.biblioteca.dao.LibroDAO;
import com.biblioteca.dao.LibroDAOImpl;
import com.biblioteca.dao.PrestamoDAO;
import com.biblioteca.dao.PrestamoDAOImpl;
import com.biblioteca.entidades.Autor;
import com.biblioteca.entidades.Libro;
import com.biblioteca.entidades.Prestamo;

import java.time.LocalDate;
import java.util.List;

public class BibliotecaServiceImpl implements BibliotecaService {

    private final AutorDAO autorDAO;
    private final LibroDAO libroDAO;
    private final PrestamoDAO prestamoDAO;

    public BibliotecaServiceImpl() {
        this.autorDAO = new AutorDAOImpl();
        this.libroDAO = new LibroDAOImpl();
        this.prestamoDAO = new PrestamoDAOImpl();
    }

    @Override
    public void registrarAutor(Autor autor) {
        autorDAO.save(autor);
    }

    @Override
    public List<Autor> listarAutores() {
        return autorDAO.findAll();
    }

    @Override
    public void registrarLibro(Libro libro) {
        libroDAO.save(libro);
    }

    @Override
    public List<Libro> listarLibros() {
        return libroDAO.findAll();
    }

    @Override
    public List<Libro> buscarLibrosPorAutor(Autor autor) {
        return libroDAO.findByAutor(autor);
    }

    @Override
    public void registrarPrestamo(Prestamo prestamo) {
        // Business logic: Check if book is already loaned?
        // For simplicity, we just save it.
        prestamoDAO.save(prestamo);
    }

    @Override
    public void devolverPrestamo(Prestamo prestamo) {
        prestamo.setDevuelto(true);
        prestamo.setFechaFin(LocalDate.now());
        prestamoDAO.update(prestamo);
    }

    @Override
    public List<Prestamo> listarPrestamos() {
        return prestamoDAO.findAll();
    }
}
