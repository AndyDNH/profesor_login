package uce.edu.web.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.web.repository.IProfesorRepo;
import uce.edu.web.repository.model.Profesor;
import uce.edu.web.service.to.ValidacionTo;


@ApplicationScoped
public class ProfesorServiceImpl implements IProfesorService{

    @Inject
    IProfesorRepo profesorRepo;

    @Override
    public List<Profesor> consultarProfesores() {
        return profesorRepo.buscarProfesores();
    }

    @Override
    public Profesor consultarProfesoresPorCedula(Integer id) {
        return profesorRepo.buscarProfesoresPorCedula(id);
    }

    @Override
    public void insertarProfesor(Profesor profesor) {
        profesorRepo.subirProfesor(profesor);
    }

    @Override
    public void removerProfesorPorId(Integer id) {
        profesorRepo.eliminarProfesorPorId(id);
    }

    @Override
    public String validarUsuario(ValidacionTo validacionTo) {
        Profesor profesor =  consultarProfesoresPorCedula(validacionTo.getCedula());
        if (profesor.getContrasenia().equals(validacionTo.getContrasenia())) {
            return profesor.getRol();
        } else {
            return "invitado";
        }
    }


}
