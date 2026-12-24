package ma.edupath.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ma.edupath.entity.enums.Domain;

import java.math.BigDecimal;

@Entity
@Table(name = "academic_records")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AcademicRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_profile_id", nullable = false)
    private StudentProfile studentProfile;

    @Column(name = "graduation_year")
    private Integer graduationYear;

    @Column(name = "general_average", precision = 4, scale = 2)
    private BigDecimal generalAverage;

    @Enumerated(EnumType.STRING)
    @Column(name = "domain" ,nullable = false)
    private Domain domain;

    private String mention;
}