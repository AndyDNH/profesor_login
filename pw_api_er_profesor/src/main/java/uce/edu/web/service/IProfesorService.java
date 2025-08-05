package uce.edu.web.service;

import java.util.List;

import uce.edu.web.repository.model.Profesor;

import uce.edu.web.service.to.ValidacionTo;

public interface IProfesorService {

    public List<Profesor> consultarProfesores();
    public Profesor consultarProfesoresPorCedula(Integer id);
    public void insertarProfesor(Profesor profesor);
    public void removerProfesorPorId(Integer id);
    public String validarUsuario(ValidacionTo validacionTo);

}
