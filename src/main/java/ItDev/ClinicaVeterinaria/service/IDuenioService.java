package ItDev.ClinicaVeterinaria.service;

import ItDev.ClinicaVeterinaria.model.Duenio;
import java.util.List;

public interface IDuenioService {

    //Metodos CRUD singular
    public void crearDuenio (Duenio duenio);
    public Duenio leerDuenio(Long id_duenio);
    public void editarDuenio (Duenio duenio);
    public void eliminarDuenio(Long id_duenio);

    //Metodos en batch
    public List<Duenio> crearDuenios (List<Duenio> duenios);
    public List<Duenio> listarDuenio();

}
