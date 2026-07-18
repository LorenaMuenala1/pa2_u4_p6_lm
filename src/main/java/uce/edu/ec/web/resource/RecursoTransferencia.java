package uce.edu.ec.web.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import uce.edu.ec.application.service.TransferenciaService;

@Path("/transferencia")
public class RecursoTransferencia {

    //post, put, delete,get
    @Inject
    private TransferenciaService transferenciaService;

    @Path("/realizar")
    @POST
    public String realizarTransferencia(TransferenciaResource transferencia){
        return transferenciaService.realizarTransferencia(transferencia.getCuentaOrigen(), 
                transferencia.getCuentaDestino(), transferencia.getMonto());
    }

    @Path("/realizarReactiva")
    @POST
    public String realizarTransferenciaReactiva(TransferenciaResource transferencia){
        return transferenciaService.realizarTransferenciaReactiva(transferencia.getCuentaOrigen(), 
                transferencia.getCuentaDestino(), transferencia.getMonto());
    }

}
