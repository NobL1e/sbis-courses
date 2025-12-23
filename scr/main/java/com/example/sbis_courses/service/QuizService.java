package com.example.sbis_courses.service;

import com.example.sbis_courses.entity.Question;
import com.example.sbis_courses.entity.Quiz;
import com.example.sbis_courses.repository.QuizRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class QuizService {
    
    private final QuizRepository quizRepository;
    
    public List<Quiz> getAllQuizzes() {
        return quizRepository.findAll();
    }
    
    public Quiz getQuizById(Long id) {
        return quizRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Тест не найден"));
    }
    
    @Transactional
    public Quiz saveQuiz(Quiz quiz) {
        return quizRepository.save(quiz);
    }
    
    /**
     * Проверяет ответы на тест
     * @param quizId ID теста
     * @param answers Мапа questionId -> selectedOption
     * @return Результат проверки
     */
    public Map<String, Object> checkAnswers(Long quizId, Map<Long, String> answers) {
        Quiz quiz = getQuizById(quizId);
        List<Question> questions = quiz.getQuestions();
        
        int totalQuestions = questions.size();
        int correctAnswers = 0;
        
        for (Question question : questions) {
            String selectedOption = answers.get(question.getId());
            if (selectedOption != null && 
                Integer.parseInt(selectedOption) == question.getCorrectOption()) {
                correctAnswers++;
            }
        }
        
        double percentage = (double) correctAnswers / totalQuestions * 100;
        
        Map<String, Object> result = new HashMap<>();
        result.put("totalQuestions", totalQuestions);
        result.put("correctAnswers", correctAnswers);
        result.put("percentage", Math.round(percentage * 100.0) / 100.0);
        result.put("quizTitle", quiz.getTitle());
        
        return result;
    }
}