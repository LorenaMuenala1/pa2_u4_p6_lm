package uce.edu.ec.application.service;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.domain.model.Auditoria;
import uce.edu.ec.infrastructure.repository.AuditoriaRepositoryImpl;


@ApplicationScoped
@Transactional
public class AuditoriaService {

    @Inject
    private AuditoriaRepositoryImpl auditoriaRepository;

    public void insertar(Auditoria auditoria) {
        this.auditoriaRepository.persist(auditoria);

    }
}
