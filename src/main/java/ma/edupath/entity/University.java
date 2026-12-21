package ma.edupath.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ma.edupath.entity.User;
import ma.edupath.entity.enums.InstitutionStatus;
import ma.edupath.entity.enums.UniversityType;

@Entity
@Table(name = "universities")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class University {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    private UniversityType type;

    private String city;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InstitutionStatus status;
}