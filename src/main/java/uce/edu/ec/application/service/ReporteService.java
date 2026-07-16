package uce.edu.ec.application.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.domain.model.Reporte;
import uce.edu.ec.infrastructure.repository.ReporteRepositoryImpl;

@ApplicationScoped
@Transactional
public class ReporteService {

    @Inject
    private ReporteRepositoryImpl reporteRepo;

    // Buscar por ID
    public Reporte buscar(Integer id) {
        return reporteRepo.findById(id);
    }

    // Guardar
    public void guardar(Reporte reporte) {
        reporteRepo.persist(reporte);
    }

 
       //Actualizar
    public void actualizar(Reporte reporteAct, Integer id){
        Reporte reporte1 = this.buscar(id);
        reporte1.setNombre(reporteAct.getNombre());
        reporte1.setComentario(reporteAct.getComentario());
        reporte1.setFecha(reporteAct.getFecha());
        reporte1.setTipo(reporteAct.getTipo());

    }

       //Actualizar
    public void actualizar1(Reporte reporte){
        Reporte reporteBase = this.buscar(reporte.getId());
    }

    // Eliminar
    public void eliminar(Integer id) {
         reporteRepo.delete(this.reporteRepo.findById(id));
    } 

    public List<Reporte> buscartodos(){
        return  this.reporteRepo.findAll().list();
    }

    


}
