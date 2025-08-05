package uce.edu.web.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import uce.edu.web.service.IProfesorService;
import uce.edu.web.service.mapper.ProfesorMapper;
import uce.edu.web.service.to.ProfesorTo;
import uce.edu.web.service.to.ValidacionTo;

@Path("/profesores")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ProfesorController {

    @Inject
    IProfesorService profesorService;

    @GET
    @Path("")
    @Operation(summary = "Consulta Profesores", description = "Devuelve todos los profesores Almacenados")
    public Response consultarProfesores() {
        List<ProfesorTo> profesores = profesorService.consultarProfesores()
                .stream().map(ProfesorMapper::toTo).collect(Collectors.toList());
        return Response.status(200).entity(profesores).build();
    }

    @GET
    @Path("/{cedula}")
    @Operation(
        summary = "Buscar Profe por Cedula",
        description = "Ingresar la cedula del profesor que se desea buscar"
    )
    public Response consultarProfesoresPorCedula(@PathParam("cedula")Integer cedula) {
        ProfesorTo pfTo = ProfesorMapper.toTo(profesorService.consultarProfesoresPorCedula(cedula));
        return Response.status(200).entity(pfTo).build();
    }


    @POST
    @Path("")
    @Operation(summary = "Crea Profesor", description = "Requiere de un objeto profesor")
    public Response crearProfesor(@RequestBody ProfesorTo profesorTo) {
        profesorService.insertarProfesor(ProfesorMapper.toEntity(profesorTo));
        return Response.status(200).build();
    }

    @POST
    @Path("/verificar")
    @Operation(
        summary = "Ingresa las credenciales",
        description = "Se necesita de un objeto tipo Verificacion"
    )
    public Response verificarCredenciales(@RequestBody ValidacionTo validacionTo){
        String respuesta = this.profesorService.validarUsuario(validacionTo);
        return Response.status(200).entity(respuesta).build();
    }

    @DELETE
    @Path("/{cedula}")
    @Operation(summary = "Borrar profesor por cedula", description = "Ingresa un id para borrar un profesor")
    public Response eliminarProfesorPorCedula(@PathParam("cedula") Integer cedula) {
        profesorService.removerProfesorPorId(cedula);
        return Response.status(200).build();
    }

}
