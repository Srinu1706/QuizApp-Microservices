package com.Quiz.model;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name = "question")
public class Questions {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @JsonProperty("questionTitle")               
    @Column(name = "question_title")
    private String question_title;

    private String option1;
    private String option2;
    private String option3;
    private String option4;

    @Column(name = "right_answer")
    private String rightAnswer;

    @JsonProperty("difficultyLevel")             // ✅ maps camelCase JSON to this field
    @Column(name = "difficulty_level")
    private String difficulty_level;

    private String language;
}
