package uce.edu.ec.web.resource;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import uce.edu.ec.application.service.ReporteService;
import uce.edu.ec.domain.model.Reporte;


@Path("/reportes")
public class ReporteResource {
    @Inject
    private ReporteService reporteService;


    // DESDE EL NAVEGADDOR SOLO PETICIONES GET
    // http://localhost:8080/reportes/porId/100
    @Path("/porId/{id}")
    @GET
    public Reporte buscarPorId(@PathParam("id") Integer id){
        return this.reporteService.buscar(id);
    }

    @Path("/todos")
    @GET
    public List<Reporte> buscarTodos(){
        return this.reporteService.buscartodos();
    }

    @Path("/guardar")
    @POST
    public void guardar(Reporte reporte){
        this.reporteService.guardar(reporte);
    }


    @Path("/actualizar/{id}")
    @PUT
    public void actualizar (Reporte reporte, @PathParam("id")Integer id){
        this.reporteService.actualizar(reporte, id);
    }

    
    @Path("/eliminar/{id}")
     @DELETE
    public void eliminar (@PathParam("id") Integer id){
        this.reporteService.eliminar(id);

    }


}

