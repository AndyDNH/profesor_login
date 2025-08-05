package uce.edu.web.repository;

import java.util.List;

import uce.edu.web.repository.model.Profesor;

public interface IProfesorRepo {

    public List<Profesor> buscarProfesores();
    public Profesor buscarProfesoresPorCedula(Integer id);
    public void subirProfesor(Profesor profesor);
    public void eliminarProfesorPorId(Integer id);
    
}
