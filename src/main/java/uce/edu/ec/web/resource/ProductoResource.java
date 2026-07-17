package uce.edu.ec.web.resource;
import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import uce.edu.ec.application.service.ProductoService;
import uce.edu.ec.domain.model.Producto;

@Path("/productos")
public class ProductoResource {

    @Inject
    private ProductoService productoService;

    @Path("/buscarId/{id}")
    @GET
    public Producto buscarPorId(@PathParam("id") Integer id){
        return this.productoService.buscarPorId(id);
        
    }

    @Path("/todos")
    @GET
    public List<Producto> buscarTodos(){
        return this.productoService.buscartodos();
    }

    @Path("/guardar")
    @POST
    public void guardar(Producto producto){
        this.productoService.guardar(producto);
    }


    @Path("/eliminar/{id}")
    @DELETE
    public void eliminar(@PathParam("id") Integer id){
        this.productoService.eliminar(id);
    }

    @Path("/actualizar/{id}")
    @PUT
    public void actualizar(Producto productoAct, @PathParam("id") Integer id){
        this.productoService.actualizar(productoAct, id);
    }

}
