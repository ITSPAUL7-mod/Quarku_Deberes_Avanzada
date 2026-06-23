package ec.edu.uce.domain.repository;

import java.math.BigDecimal;


public interface TransferenciaRepository{

    public void realizarTransferencia(Integer idCuentaOrigen, Integer idCuentaDestino, BigDecimal monto);
}
