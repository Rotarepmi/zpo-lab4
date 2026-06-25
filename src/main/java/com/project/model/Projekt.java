package com.project.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "projekt", indexes = @Index(name = "idx_nazwa_projektu", columnList = "nazwa"))
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
    @AllArgsConstructor
public class Projekt {
    @JsonCreator
    public Projekt(@JsonProperty("projektId") Integer projektId) {
        this.projektId = projektId;
    }

    public Projekt(String projektId) {
        this.projektId = Integer.valueOf(projektId);
    }

    @Id
    @GeneratedValue
    @Column(name = "projekt_id") //tylko jeżeli nazwa kolumny w bazie danych ma być inna od nazwy zmiennej
    private Integer projektId;

    /* DONE:
     * Uzupełnij kod o zmienne reprezentujące pozostałe pola tabeli 'projekt' (patrz rys. 3.1),
     * następnie wygeneruj dla nich tzw. akcesory i mutatory (Source -> Generate Getters and Setters).
     * Ponadto dodaj pusty konstruktor oraz konstruktor uwzględniający wszystkie pola.
     * Alternatywnie wykorzystaj adnotacje biblioteki Lombok.
     */
    @NotBlank(message = "Pole nazwa nie może być puste!")
    @Size(min = 3, max = 50, message = "Nazwa musi zawierać od {min} do {max} znaków!")
    @Column(nullable = false, length = 50)
    private String nazwa;

    @NotBlank(message = "Pole opis nie może być puste!")
    @Size(max = 1000, message = "Opis nie może przekraczać {max} znaków!")
    @Column(nullable = false, length = 1000)
    private String opis;

    @CreatedDate
    @Column(name = "dataczas_utworzenia", nullable = false, updatable = false)
    private LocalDateTime dataCzasUtworzenia;

    @LastModifiedDate
    @Column(name = "dataczas_modyfikacji", insertable = false)
    private LocalDateTime dataCzasModyfikacji;

    @Column(name = "data_oddania")
    private LocalDate dataOddania;

    @OneToMany(mappedBy = "projekt")
    @JsonIgnoreProperties({"projekt"})
    private List<Zadanie> zadania;

    @ManyToMany
    @JoinTable(name = "projekt_student",
               joinColumns = {@JoinColumn(name = "projekt_id")},
               inverseJoinColumns = {@JoinColumn(name = "student_id")})
    @JsonIgnoreProperties({"projekty"})
    @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    private Set<Student> studenci;
}