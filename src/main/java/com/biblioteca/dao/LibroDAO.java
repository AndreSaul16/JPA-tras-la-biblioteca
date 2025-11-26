package com.biblioteca.dao;

import com.biblioteca.entidades.Autor;
import com.biblioteca.entidades.Libro;

import java.util.List;

public interface LibroDAO extends IGenericDAO<Libro, Long> {
    List<Libro> findByAutor(Autor autor);
}
