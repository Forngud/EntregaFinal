package api.monedas.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import api.monedas.dominio.Moneda;
import api.monedas.repositorios.MonedaRepositorio;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/monedas")
@CrossOrigin
public class MonedaControlador {

    @Autowired
    private MonedaRepositorio repositorio;

    @GetMapping("/listar")
    public List<Moneda> listar() {
        return repositorio.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Moneda> obtener(@PathVariable int id) {
        return repositorio.findById(id);
    }

    @PostMapping("/crear")
    public Moneda crear(@RequestBody Moneda moneda) {
        return repositorio.save(moneda);
    }

    @PutMapping("/editar/{id}")
    public Moneda editar(@PathVariable int id, @RequestBody Moneda moneda) {
        moneda.setId(id);
        return repositorio.save(moneda);
    }

    @DeleteMapping("/eliminar/{id}")
    public void eliminar(@PathVariable int id) {
        repositorio.deleteById(id);
    }
}
