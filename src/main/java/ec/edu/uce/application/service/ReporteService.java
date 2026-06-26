package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Reporte;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ReporteService {

    public void guardarReporte(Reporte reporte){

        reporte.persist();

    }

    public Reporte buscarReporteporId(Integer id){

        return Reporte.findById(id);

    }

}
