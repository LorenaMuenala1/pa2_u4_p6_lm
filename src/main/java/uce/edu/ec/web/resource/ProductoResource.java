package uce.edu.ec.web.resource;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;
import uce.edu.ec.application.service.ProductoService;
import uce.edu.ec.domain.model.Producto;

@Path("/productos")
public class ProductoResource {

    @Inject
    private ProductoService productoService;

    public Producto buscarPorId(Integer id){
        return this.productoService.buscarPorId(id);
        
    }

}
