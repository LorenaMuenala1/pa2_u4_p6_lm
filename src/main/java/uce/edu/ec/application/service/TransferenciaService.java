package uce.edu.ec.application.service;

import java.math.BigDecimal;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TransferenciaService {

    @Inject
    private CuentaBancariaService bancariaService;

    @Inject
    private MailService mailService;

    @Inject
    private AuditoriaService auditoriaService;

    public String realizarTransferencia(String cuentaOrigen, String cuentaDestino, BigDecimal monto) {

        // ID del hilo
        System.out.println("ID del hilo: " + Thread.currentThread().getId());

        // Inicio de la medición
        long inicio = System.nanoTime();

        BigDecimal saldoDestino = this.bancariaService.agregaMonto(cuentaDestino, monto);
        BigDecimal saldoOrigen = this.bancariaService.restaMonto(cuentaDestino, monto);

        this.mailService.enviarMail("lore@gmail.com", "asunto", "mensaje");
        this.auditoriaService.guardar("auditoria");

        // Fin de la medición
        long fin = System.nanoTime();

        long tiempoMs = (fin - inicio) / 1_000_000;

        String mensaje = "se realizo con exito, su saldo destino es " + saldoDestino + "Su saldo origen es: "
                + saldoOrigen;

        System.out.println("Tiempo de demora: " + tiempoMs + " ms");
        return mensaje;
    }

    public String realizarTransferenciaReactiva(String cuentaOrigen, String cuentaDestino, BigDecimal monto) {

        System.out.println("ID del hilo: " + Thread.currentThread().getId());

        long inicio = System.nanoTime();

        Uni<BigDecimal> saldoDestino = this.bancariaService.agregaMontoPromesa(cuentaDestino, monto);
        Uni<BigDecimal> saldoOrigen = this.bancariaService.restaMontoPromesa(cuentaDestino, monto);

        this.mailService.enviarMail("lore@gmail.com", "asunto", "mensaje");
        this.auditoriaService.guardar("auditoria");

        long fin = System.nanoTime();

        long tiempoMs = (fin - inicio) / 1_000_000;

        Uni.combine().all().unis(saldoDestino, saldoOrigen)
                .asTuple()
                .map((resultado -> {
                    String mensaje = "se realizo con exito, su saldo destino es " + resultado.getItem1()
                            + "Su saldo origen es: "
                            + resultado.getItem2();
                            System.out.println(mensaje);

                            return mensaje;
                }));

        System.out.println("Tiempo de demora: " + tiempoMs + " ms");
        return "finalizado";
    }

}
