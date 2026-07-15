package uce.edu.ec.application.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.domain.model.Producto;
import uce.edu.ec.infrastructure.repository.ProductoRepositoryImpl;

@ApplicationScoped
@Transactional
public class ProductoService {

    @Inject
    private ProductoRepositoryImpl productoRepo;

    public void crear(Producto producto){
        this.productoRepo.persist(producto);
    }

    public Producto buscarPorId(Integer id){
        return this.productoRepo.findById(id);

    }

    public void eliminar(Producto producto){
        this.productoRepo.delete(producto);
    }

    public void actualizar(Producto productoAct,Integer id){
        Producto prod = this.buscarPorId(id);
        prod.setNombre(productoAct.getNombre());
        prod.setRegistroSanitario(productoAct.getRegistroSanitario());
        prod.setFechaCaducidad(productoAct.getFechaCaducidad());
        prod.setFechaElaboracion(productoAct.getFechaElaboracion());

    }

    public List<Producto> buscartodos(){
        return (List<Producto>) this.productoRepo.findAll();
}
}
