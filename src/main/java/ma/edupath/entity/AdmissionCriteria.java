package ma.edupath.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ma.edupath.entity.enums.DataSource;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "admission_criteria")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AdmissionCriteria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "program_id", nullable = false)
    private ma.edupath.model.Program program;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "academic_year_id", nullable = false)
    private AcademicYear academicYear;

    @Column(name = "min_average", precision = 4, scale = 2)
    private BigDecimal minAverage;

    @Column(name = "other_conditions")
    private String otherConditions;

    @Column(name = "verified_at")
    private LocalDate verifiedAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "data_source")
    private DataSource dataSource;
}