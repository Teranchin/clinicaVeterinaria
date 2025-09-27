package ItDev.ClinicaVeterinaria.service;

import ItDev.ClinicaVeterinaria.model.Duenio;
import ItDev.ClinicaVeterinaria.repository.IDuenioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DuenioService implements IDuenioService{

    @Autowired
    private IDuenioRepository duenioRepo;


    @Override
    public void crearDuenio(Duenio duenio) {
        duenioRepo.save(duenio);
    }

    @Override
    public Duenio leerDuenio(Long id_duenio) {
        Duenio due = duenioRepo.findById(id_duenio).orElse(null);
        return due;
    }

    @Override
    public void editarDuenio(Duenio duenio) {
        this.crearDuenio(duenio);
    }

    @Override
    public void eliminarDuenio(Long id_duenio) {
        duenioRepo.deleteById(id_duenio);
    }

    @Override
    public List<Duenio> crearDuenios(List<Duenio> duenios) {
        List<Duenio> due = duenioRepo.saveAll(duenios);
        return due;
    }

    @Override
    public List<Duenio> listarDuenio() {
        List<Duenio> listarDuenios = duenioRepo.findAll();
        return listarDuenios;
    }
}
