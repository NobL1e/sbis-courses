package com.example.sbis_courses.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "courses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Название курса обязательно")
    @Column(nullable = false)
    private String title;
    
    @Column(length = 1000)
    private String description;
    
    @Min(value = 1, message = "Продолжительность должна быть не менее 1 часа")
    private Integer durationHours;
    
    private String targetAudience;
    
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Quiz> quizzes = new ArrayList<>();
    
    // Конструктор для удобства
    public Course(String title, String description, Integer durationHours, String targetAudience) {
        this.title = title;
        this.description = description;
        this.durationHours = durationHours;
        this.targetAudience = targetAudience;
    }
}