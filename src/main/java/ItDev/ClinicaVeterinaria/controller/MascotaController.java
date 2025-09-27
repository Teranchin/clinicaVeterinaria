package ItDev.ClinicaVeterinaria.controller;

import ItDev.ClinicaVeterinaria.dto.MascotaDuenioDTO;
import ItDev.ClinicaVeterinaria.model.Mascota;
import ItDev.ClinicaVeterinaria.service.IMascotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MascotaController {

    @Autowired
    private IMascotaService mascoServ;

    @PostMapping("mascotas/crear")
    public String crearMascota(@RequestBody Mascota masco) {
        mascoServ.crearMascota(masco);
        return "Mascota creada correctamente";
    }

    @PostMapping("mascotas/crear_mascotas")
    public String crearMascotas(@RequestBody List<Mascota> masco) {

        List<Mascota> nuevasMascotas = mascoServ.crearMascotas(masco);
        return "Lista de Mascotas creadas correctamente";
    }

    @PutMapping("mascotas/editar")
    public Mascota editarMascota(@RequestBody Mascota masco)
    {
        mascoServ.editarMascota(masco);
        return mascoServ.leerMascota(masco.getId_mascota());
    }

    @GetMapping("mascotas/leer")
    public List<Mascota> listMascota(){

        return mascoServ.listarMascota();
    }

    @DeleteMapping("/mascota/eliminar/{id_mascota}")
    public String eliminarMascota(@PathVariable Long id_mascota)
    {
        mascoServ.eliminarMascota(id_mascota);
        return "Mascota eliminada correctamente";
    }

    // 3 Obtener el listado de todas las mascotas especie "Perro" y raza "Labrador y Cocker"

    @GetMapping("mascotas/raza")
    public List<Mascota> mascoRaza() {
        return mascoServ.listarLabradores();
    }
    //4
    @GetMapping("mascotas/con_duenio")
    public List<MascotaDuenioDTO> obtenerMascotasConDuenios(){
        return mascoServ.listarMascotaDuenios();
    }


}
