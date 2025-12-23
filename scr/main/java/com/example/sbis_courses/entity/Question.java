package com.example.sbis_courses.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "questions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Question {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Текст вопроса обязателен")
    @Column(length = 1000, nullable = false)
    private String text;
    
    @NotBlank(message = "Вариант 1 обязателен")
    @Column(name = "option_1", nullable = false)
    private String option1;
    
    @NotBlank(message = "Вариант 2 обязателен")
    @Column(name = "option_2", nullable = false)
    private String option2;
    
    @Column(name = "option_3")
    private String option3;
    
    @Column(name = "option_4")
    private String option4;
    
    @Min(value = 1, message = "Правильный вариант должен быть от 1 до 4")
    @Max(value = 4, message = "Правильный вариант должен быть от 1 до 4")
    private Integer correctOption;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_id")
    private Quiz quiz;
    
    // Конструктор для удобства
    public Question(String text, String option1, String option2, 
                   String option3, String option4, Integer correctOption, Quiz quiz) {
        this.text = text;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.option4 = option4;
        this.correctOption = correctOption;
        this.quiz = quiz;
    }
}