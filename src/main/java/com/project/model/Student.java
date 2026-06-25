package com.project.model;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "student",
       indexes = { @Index(name = "idx_nazwisko", columnList = "nazwisko", unique = false),
                   @Index(name = "idx_nr_indeksu", columnList = "nr_indeksu", unique = true) })
@Getter
@Setter
@Builder
@NoArgsConstructor
    @AllArgsConstructor
public class Student {
    @JsonCreator
    public Student(@JsonProperty("studentId") Integer studentId) {
        this.studentId = studentId;
    }

    public Student(String studentId) {
        this.studentId = Integer.valueOf(studentId);
    }

    @Id
    @GeneratedValue
    @Column(name = "student_id")
    private Integer studentId;

    /* DONE:
     * Uzupełnij kod o zmienne reprezentujące pozostałe pola tabeli 'projekt' (patrz rys. 3.1),
     * następnie wygeneruj dla nich tzw. akcesory i mutatory (Source -> Generate Getters and Setters).
     * Ponadto dodaj pusty konstruktor oraz konstruktor uwzględniający wszystkie pola.
     * Alternatywnie wykorzystaj adnotacje biblioteki Lombok.
     */
    @NotBlank(message = "Pole imię nie może być puste!")
    @Size(max = 50, message = "Imię nie może przekraczać {max} znaków!")
    @Column(nullable = false, length = 50)
    private String imie;

    @NotBlank(message = "Pole nazwisko nie może być puste!")
    @Size(max = 100, message = "Nazwisko nie może przekraczać {max} znaków!")
    @Column(nullable = false, length = 100)
    private String nazwisko;

    @NotBlank(message = "Pole nr indeksu nie może być puste!")
    @Size(min = 1, max = 20, message = "Nr indeksu musi zawierać od {min} do {max} znaków!")
    @Column(name = "nr_indeksu", nullable = false, length = 20, unique = true)
    private String nrIndeksu;

    @Email(message = "Niepoprawny format adresu email!")
    @Size(max = 100, message = "Email nie może przekraczać {max} znaków!")
    @Column(length = 100)
    private String email;

    @NotNull
    @Column(nullable = false)
    private Boolean stacjonarny;

    @ManyToMany(mappedBy = "studenci")
    @JsonIgnoreProperties({"studenci"})
    private Set<Projekt> projekty;
}
