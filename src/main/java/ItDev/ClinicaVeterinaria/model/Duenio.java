package ItDev.ClinicaVeterinaria.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Entity
public class Duenio {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id_duenio;
    private String dni;
    private String nombre;
    private String apellido;
    private String celular;

   /* @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Mascota> mascotas;*/

    public Duenio() {
    }

    public Duenio(Long id_duenio, String dni, String nombre, String apellido, String celular) {
        this.id_duenio = id_duenio;
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.celular = celular;
    }
}
