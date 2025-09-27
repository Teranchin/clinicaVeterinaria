package ItDev.ClinicaVeterinaria.service;

import ItDev.ClinicaVeterinaria.dto.MascotaDuenioDTO;
import ItDev.ClinicaVeterinaria.model.Mascota;
import ItDev.ClinicaVeterinaria.repository.IMascotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MascotaService implements IMascotaService{

    @Autowired
    private IMascotaRepository mascoRepo;

    @Override
    public void crearMascota(Mascota mas) {
        mascoRepo.save(mas);
    }

    @Override
    public List<Mascota> crearMascotas(List<Mascota> mascotas) {
        List<Mascota> masc = mascoRepo.saveAll(mascotas);
        return masc ;
    }

    @Override
    public void editarMascota(Mascota mas) {
        this.crearMascota(mas);

    }

    @Override
    public List<Mascota> listarMascota() {
        List<Mascota> listarMasco = mascoRepo.findAll();
        return listarMasco;
    }


    @Override
    public void eliminarMascota(Long id_mascota) {
        mascoRepo.deleteById(id_mascota);

    }
    @Override
    public Mascota leerMascota(Long id_mascota) {
        Mascota mas = mascoRepo.findById(id_mascota).orElse(null);
        return mas;
    }

    @Override
    public List<Mascota> listarLabradores() {
        return mascoRepo.raza();
    }

    @Override
    public List<MascotaDuenioDTO> listarMascotaDuenios() {
        return mascoRepo.obtenerMascoConDuenios();
    }
}
