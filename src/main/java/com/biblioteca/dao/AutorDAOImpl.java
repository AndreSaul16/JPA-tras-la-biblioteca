package com.biblioteca.dao;

import com.biblioteca.entidades.Autor;
import com.biblioteca.entidades.Libro;
import com.biblioteca.entidades.Prestamo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class AutorDAOImpl extends GenericDAOImpl<Autor, Long> implements AutorDAO {
}
