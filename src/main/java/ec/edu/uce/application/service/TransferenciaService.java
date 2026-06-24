package ec.edu.uce.application.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.domain.model.Cuenta;
import ec.edu.uce.domain.model.Transferencia;
import ec.edu.uce.domain.repository.CuentaRepository;
import ec.edu.uce.domain.repository.TransferenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TransferenciaService {

    @Inject
    CuentaRepository cuentaRepository;

    @Inject
    TransferenciaRepository transferenciaRepository;

    public void envio(Integer idOrigen, Integer idDestino, BigDecimal monto) {

        Cuenta origen = cuentaRepository.buscarcuenta(idOrigen);
        Cuenta destino = cuentaRepository.buscarcuenta(idDestino);

        if (origen == null || destino == null) {
            throw new RuntimeException("Cuenta no encontrada");
        }

        if (origen.getSaldo().compareTo(monto) < 0) {
            throw new RuntimeException("Saldo insuficiente");
        }

        origen.setSaldo(origen.getSaldo().subtract(monto));
        destino.setSaldo(destino.getSaldo().add(monto));

        Transferencia transferencia = new Transferencia();

        List<Cuenta> cuentas = new ArrayList<>();
        cuentas.add(origen);
        cuentas.add(destino);

        transferencia.setMonto(monto);
        transferencia.setFecha(LocalDateTime.now());

        transferenciaRepository.guardar(transferencia);

    }
}