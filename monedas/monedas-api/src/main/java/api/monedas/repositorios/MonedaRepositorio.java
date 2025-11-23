package api.monedas.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import api.monedas.dominio.Moneda;

@Repository
public interface MonedaRepositorio extends JpaRepository<Moneda, Integer> {

}
