package ma.edupath.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ma.edupath.entity.enums.EstablishmentType;

@Entity
@Table(name = "establishments")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Establishment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "university_id", nullable = false)
    private University university;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    private EstablishmentType type;

    private String city;
}