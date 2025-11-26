package com.biblioteca.dao;

import com.biblioteca.entidades.Autor;
import com.biblioteca.entidades.Libro;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class LibroDAOImpl extends GenericDAOImpl<Libro, Long> implements LibroDAO {
    @Override
    public List<Libro> findByAutor(Autor autor) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Libro> query = em.createQuery("SELECT l FROM Libro l WHERE l.autor = :autor", Libro.class);
            query.setParameter("autor", autor);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}
