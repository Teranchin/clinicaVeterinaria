package ItDev.ClinicaVeterinaria.controller;

import ItDev.ClinicaVeterinaria.model.Duenio;
import ItDev.ClinicaVeterinaria.service.IDuenioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Query;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class DuenioController {

    @Autowired
    private IDuenioService duenioServ;

    @PostMapping("duenio/crear")
    public String crearDuenio(@RequestBody Duenio duenio) {
        duenioServ.crearDuenio(duenio);
        return "Duenio creada correctamente -->" + duenio.getNombre();
    }

    @PutMapping("duenio/editar")
    public Duenio editarDuenio(@RequestBody Duenio duenio) {
        duenioServ.editarDuenio(duenio);
        return duenioServ.leerDuenio(duenio.getId_duenio());
    }

    @GetMapping("duenio/leer_duenio/{id_duenio}")
    public ResponseEntity<Duenio> leerDuenio(@PathVariable Long id_duenio) {
        Duenio duenio = duenioServ.leerDuenio(id_duenio);
        return ResponseEntity.ok(duenio);
    }


    @DeleteMapping("/duenio/eliminar/{id_duenio}")
    public String eliminarDuenio(@PathVariable Long id_duenio) {
        duenioServ.eliminarDuenio(id_duenio);
        return "Duenio eliminado correctamente -->" + id_duenio;
    }

    @PostMapping("/duenio/crear_duenios")
    public String crearDuenios(@RequestBody List<Duenio> due) {
        List<Duenio> batchDuenios = duenioServ.crearDuenios(due);
        return "Batch de Duenios creados correctamente -->";
    }

    @GetMapping("/duenio/listar")
    public List<Duenio> listDuenio() {
        return duenioServ.listarDuenio();
    }


}
