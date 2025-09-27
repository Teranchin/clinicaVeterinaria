package ItDev.ClinicaVeterinaria.repository;

import ItDev.ClinicaVeterinaria.dto.MascotaDuenioDTO;
import ItDev.ClinicaVeterinaria.model.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IMascotaRepository extends JpaRepository<Mascota, Long> {

    //Listar todas las macotas de especie perro y raza labrador
    @Query("SELECT new ItDev.ClinicaVeterinaria.model.Mascota(" +
            "m.nombre, m.especie, m.raza) " +
            "FROM Mascota m WHERE m.especie = 'Perro'")
    List<Mascota> raza();

    @Query("SELECT new ItDev.ClinicaVeterinaria.dto.MascotaDuenioDTO(" +
            "m.nombre, m.especie, m.raza, d.nombre, d.apellido) " +
            "FROM Mascota m JOIN m.duenio d ")
    List<MascotaDuenioDTO> obtenerMascoConDuenios();



}
