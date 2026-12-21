package ma.edupath.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ma.edupath.entity.enums.EligibilityStatus;

@Entity
@Table(name = "recommendations")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Recommendation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "analysis_id", nullable = false)
    private OrientationAnalysis analysis;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "program_id", nullable = false)
    private ma.edupath.model.Program program;

    @Enumerated(EnumType.STRING)
    private EligibilityStatus eligibility;

    @Column(name = "compatibility_score")
    private Integer compatibilityScore;

    @Column(name = "rank_value")
    private Integer rank;
}