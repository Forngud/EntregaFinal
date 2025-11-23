package api.monedas.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import api.monedas.dominio.ValorMoneda;
import api.monedas.repositorios.ValorMonedaRepositorio;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/valores")
@CrossOrigin
public class ValorMonedaControlador {

    @Autowired
    private ValorMonedaRepositorio repositorio;

    @GetMapping("/listar")
    public List<ValorMoneda> listar() {
        return repositorio.findAll();
    }

    @GetMapping("/{id}")
    public Optional<ValorMoneda> obtener(@PathVariable int id) {
        return repositorio.findById(id);
    }

    @PostMapping("/crear")
    public ValorMoneda crear(@RequestBody ValorMoneda vm) {
        return repositorio.save(vm);
    }

    @PutMapping("/editar/{id}")
    public ValorMoneda editar(@PathVariable int id, @RequestBody ValorMoneda vm) {
        vm.setId(id);
        return repositorio.save(vm);
    }

    @DeleteMapping("/eliminar/{id}")
    public void eliminar(@PathVariable int id) {
        repositorio.deleteById(id);
    }

    // BUSCAR POR RANGO DE FECHAS
    @GetMapping("/rango/{idMoneda}/{fechaInicio}/{fechaFin}")
    public List<ValorMoneda> buscarPorRango(
            @PathVariable int idMoneda,
            @PathVariable String fechaInicio,
            @PathVariable String fechaFin) {

        LocalDate f1 = LocalDate.parse(fechaInicio);
        LocalDate f2 = LocalDate.parse(fechaFin);

        return repositorio.listarPorRangoFechas(idMoneda, f1, f2);
    }
}
