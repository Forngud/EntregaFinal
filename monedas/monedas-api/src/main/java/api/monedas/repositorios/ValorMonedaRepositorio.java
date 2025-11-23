package api.monedas.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import api.monedas.dominio.ValorMoneda;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ValorMonedaRepositorio extends JpaRepository<ValorMoneda, Integer> {

    @Query("SELECT v FROM ValorMoneda v " +
            "WHERE v.moneda.id = ?1 " +
            "AND v.fecha BETWEEN ?2 AND ?3 " +
            "ORDER BY v.fecha ASC")
    public List<ValorMoneda> listarPorRangoFechas(int idMoneda, LocalDate fechaInicio, LocalDate fechaFin);
}
