package com.example.sbis_courses.config;

import com.example.sbis_courses.entity.Course;
import com.example.sbis_courses.entity.Question;
import com.example.sbis_courses.entity.Quiz;
import com.example.sbis_courses.repository.CourseRepository;
import com.example.sbis_courses.repository.QuizRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DataInitializer {
    
    private final CourseRepository courseRepository;
    private final QuizRepository quizRepository;
    
    @PostConstruct
    public void init() {
        // Создаем демо-курс по Электронной подписи
        Course epCourse = new Course(
            "Электронная подпись (ЭП) в СБИС",
            "Курс по основам работы с электронной подписью в системе СБИС. " +
            "Изучите виды ЭП, их юридическую силу и применение в документообороте.",
            4,
            "Все сотрудники, работающие с документами"
        );
        
        Course savedCourse = courseRepository.save(epCourse);
        
        // Создаем тест для курса
        Quiz epQuiz = new Quiz(
            "Основы электронной подписи",
            "Тест по основам электронной подписи в СБИС",
            savedCourse
        );
        
        Quiz savedQuiz = quizRepository.save(epQuiz);
        
        // Создаем вопросы для теста
        Question q1 = new Question(
            "Что такое электронная подпись (ЭП)?",
            "Просто сканированная подпись",
            "Реквизит электронного документа, позволяющий установить авторство",
            "Графическое изображение подписи",
            "Пароль для доступа к документу",
            2,
            savedQuiz
        );
        
        Question q2 = new Question(
            "Какой вид ЭП имеет такую же юридическую силу, как и собственноручная подпись?",
            "Простая электронная подпись",
            "Усиленная неквалифицированная электронная подпись",
            "Усиленная квалифицированная электронная подпись",
            "Все виды имеют одинаковую силу",
            3,
            savedQuiz
        );
        
        Question q3 = new Question(
            "Для каких документов в СБИС чаще всего используется ЭП?",
            "Только для налоговых отчетов",
            "Только для внутренних документов",
            "Для любых электронных документов (договоры, отчеты, акты)",
            "Только для финансовых документов",
            3,
            savedQuiz
        );
        
        Question q4 = new Question(
            "Что такое сертификат ключа проверки ЭП?",
            "Документ, подтверждающий оплату услуг",
            "Электронный документ, связывающий ключ ЭП с её владельцем",
            "Лицензия на использование СБИС",
            "Инструкция по настройке ЭП",
            2,
            savedQuiz
        );
        
        Question q5 = new Question(
            "Сколько ключей используется в асимметричной криптографии для ЭП?",
            "Один ключ для всех операций",
            "Два ключа: закрытый и открытый",
            "Три ключа: основной, резервный и аварийный",
            "Ключи не используются в ЭП",
            2,
            savedQuiz
        );
        
        // Добавляем еще один курс для демонстрации
        Course secondCourse = new Course(
            "Работа с первичными документами в СБИС",
            "Обучение правильному оформлению и ведению первичной документации",
            6,
            "Бухгалтеры, экономисты, менеджеры"
        );
        
        courseRepository.save(secondCourse);
        
        Course thirdCourse = new Course(
            "CRM-система СБИС: работа с клиентами",
            "Освоение инструментов для управления взаимоотношениями с клиентами",
            8,
            "Менеджеры по продажам, руководители отделов"
        );
        
        courseRepository.save(thirdCourse);
        
        System.out.println("Демо-данные успешно загружены!");
        System.out.println("Создано курсов: " + courseRepository.count());
        System.out.println("Создано тестов: " + quizRepository.count());
    }
}