package com.pet.app.model;

import jakarta.persistence.Id;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class ShelterOwner {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false)
    private Long id;
    private Integer age;
    @Column(nullable = false)
    private String fullName,
            gender,
            ocupation,
            maritalState,
            email,
            phone,
            direction,
            locality,
            neighborhood;
	/*
	 * Se decide retirar esta línea porque no es necesario crear una clase
	 * llave foránea para los refugios. Esto para aplicar la lógica del dueño
	 * teniendo varios refugios.
    @Column(nullable = false)
	private Long shelterId;
	*/
}
