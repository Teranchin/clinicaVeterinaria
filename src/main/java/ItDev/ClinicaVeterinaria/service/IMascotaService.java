package ItDev.ClinicaVeterinaria.service;

import ItDev.ClinicaVeterinaria.dto.MascotaDuenioDTO;
import ItDev.ClinicaVeterinaria.model.Mascota;

import java.util.List;

public interface IMascotaService {

    //Metodos CRUD singular
    public void crearMascota (Mascota mascota);
    public void editarMascota (Mascota mascota);
    public void eliminarMascota (Long id_mascota);
    public Mascota leerMascota (Long id_mascota);

    //Metodos en batch
    public List<Mascota> crearMascotas (List<Mascota> mascotas);
    public List<Mascota> listarMascota();

    public List<Mascota> listarLabradores();
    public List<MascotaDuenioDTO> listarMascotaDuenios();



}
