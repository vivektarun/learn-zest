package in.learnzest.LearnZestBackendService.entity;

// Question.java
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "questions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Question extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_id", nullable = false)
    private Quiz quiz;

    @Column(nullable = false)
    private String text;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private QuestionType type;

    @Column(precision = 4, scale = 2, nullable = false)
    private BigDecimal points;

    @Column(name = "negative_points", precision = 4, scale = 2, nullable = false)
    @Builder.Default
    private BigDecimal negativePoints = BigDecimal.ZERO;

    // One-to-many answers to question
    @OneToMany(
            mappedBy = "question",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @Builder.Default
    private Set<Answer> answers = new HashSet<>();

    // One-to-many submissionAnswers referencing this question
    @OneToMany(
            mappedBy = "question",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @Builder.Default
    private Set<SubmissionAnswer> submissionAnswers = new HashSet<>();
}
