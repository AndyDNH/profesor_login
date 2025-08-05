package uce.edu.web.service.mapper;

import uce.edu.web.repository.model.Profesor;
import uce.edu.web.service.to.ProfesorTo;

public class ProfesorMapper {

    public static ProfesorTo toTo(Profesor profe ){
        ProfesorTo profTo = new ProfesorTo();
        profTo.setApellido(profe.getApellido());
        profTo.setCedula(profe.getCedula());
        profTo.setFechaNaciemiento(profe.getFechaNaciemiento());
        profTo.setNombre(profe.getNombre());
        profTo.setRol(profe.getRol());
        profTo.setContrasenia(profe.getContrasenia());
        return profTo;
    }

    public static Profesor toEntity(ProfesorTo profeTo ){
        Profesor prof = new Profesor();
        prof.setApellido(profeTo.getApellido());
        prof.setCedula(profeTo.getCedula());
        prof.setFechaNaciemiento(profeTo.getFechaNaciemiento());
        prof.setNombre(profeTo.getNombre());
        prof.setRol(profeTo.getRol());
        prof.setContrasenia(profeTo.getContrasenia());
        return prof;
    }

}
