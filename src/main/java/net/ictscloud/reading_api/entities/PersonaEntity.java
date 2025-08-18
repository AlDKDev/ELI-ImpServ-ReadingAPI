package net.ictscloud.reading_api.entities;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Entity
@Table(name = "persona")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class PersonaEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", length = 50)
    private String nombre;
    @Column(name = "apellido", columnDefinition = "VARCHAR(60)")
    private String apellido;
    @Column(name = "dni", unique = true, length = 8)
    private String dni;
}
