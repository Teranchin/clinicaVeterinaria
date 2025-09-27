package ItDev.ClinicaVeterinaria.repository;

import ItDev.ClinicaVeterinaria.model.Duenio;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;


@Repository
public interface IDuenioRepository extends JpaRepository<Duenio, Long>{


}
