package uce.edu.web.repository;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import uce.edu.web.repository.model.Profesor;

@ApplicationScoped
@Transactional
public class ProfesorRepoImpl implements IProfesorRepo {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Profesor> buscarProfesores() {
        TypedQuery<Profesor> mQuery = this.entityManager.createQuery("SELECT p FROM Profesor p", Profesor.class);
        return mQuery.getResultList();
    }

    @Override
    public Profesor buscarProfesoresPorCedula(Integer cedula) {
        TypedQuery<Profesor> mQuery = this.entityManager
                .createQuery("SELECT p FROM Profesor p WHERE p.cedula =: cedula", Profesor.class);
                mQuery.setParameter("cedula", cedula);
                return mQuery.getSingleResult();
    }

    @Override
    public void subirProfesor(Profesor profesor) {
        this.entityManager.persist(profesor);
    }

    @Override
    public void eliminarProfesorPorId(Integer cedula) {
        Profesor profesor = buscarProfesoresPorCedula(cedula);
        this.entityManager.createQuery("DELETE FROM Profesor p WHERE p.cedula =: cedula")
                .setParameter("cedula", profesor.getCedula())
                .executeUpdate();
        // or
        // this.entityManager.remove(profesor);
    }

}
