package ma.edupath.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ma.edupath.entity.Establishment;
import ma.edupath.entity.enums.Domain;

@Entity
@Table(name = "programs")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Program {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "establishment_id", nullable = false)
    private Establishment establishment;

    @Column(nullable = false)
    private String title;

    @Column(name = "duration_years")
    private Integer durationYears;

    private String language;

    @Enumerated(EnumType.STRING)
    @Column(name = "domain" ,nullable = false)
    private Domain domain;

    @Column(nullable = false)
    private boolean active = true;
}