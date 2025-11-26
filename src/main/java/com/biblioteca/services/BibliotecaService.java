package com.biblioteca.services;

import com.biblioteca.entidades.Autor;
import com.biblioteca.entidades.Libro;
import com.biblioteca.entidades.Prestamo;

import java.util.List;

public interface BibliotecaService {
    void registrarAutor(Autor autor);

    List<Autor> listarAutores();

    void registrarLibro(Libro libro);

    List<Libro> listarLibros();

    List<Libro> buscarLibrosPorAutor(Autor autor);

    void registrarPrestamo(Prestamo prestamo);

    void devolverPrestamo(Prestamo prestamo);

    List<Prestamo> listarPrestamos();
}
