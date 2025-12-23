/**
 * Загружает все тесты с сервера и отображает их
 */
function loadQuizzes() {
    $.ajax({
        url: '/api/quizzes',
        type: 'GET',
        success: function(quizzes) {
            displayQuizzes(quizzes);
        },
        error: function(error) {
            console.error('Ошибка загрузки тестов:', error);
            $('#testsAccordion').html(`
                <div class="alert alert-danger">
                    <i class="bi bi-exclamation-triangle me-2"></i>
                    Не удалось загрузить тесты. Пожалуйста, обновите страницу.
                </div>
            `);
        }
    });
}

/**
 * Отображает тесты в аккордеоне
 */
function displayQuizzes(quizzes) {
    const accordion = $('#testsAccordion');
    accordion.empty();
    
    if (quizzes.length === 0) {
        accordion.html(`
            <div class="alert alert-info">
                <i class="bi bi-info-circle me-2"></i>
                На данный момент тесты отсутствуют.
            </div>
        `);
        return;
    }
    
    quizzes.forEach((quiz, quizIndex) => {
        const accordionId = `quizAccordion${quiz.id}`;
        const accordionItem = $(`
            <div class="accordion-item">
                <h2 class="accordion-header" id="heading${quiz.id}">
                    <button class="accordion-button collapsed" type="button" 
                            data-bs-toggle="collapse" data-bs-target="#${accordionId}"
                            aria-expanded="false" aria-controls="${accordionId}">
                        <i class="bi bi-question-square me-2"></i>
                        ${quiz.title}
                        <span class="badge bg-secondary ms-2">${quiz.questions.length} вопросов</span>
                    </button>
                </h2>
                <div id="${accordionId}" class="accordion-collapse collapse" 
                     aria-labelledby="heading${quiz.id}" data-bs-parent="#testsAccordion">
                    <div class="accordion-body">
                        <p class="mb-3">${quiz.description || 'Тест по материалам курса'}</p>
                        
                        <!-- Форма с вопросами -->
                        <form id="quizForm${quiz.id}" class="quiz-form">
                            ${generateQuestionsHTML(quiz.questions)}
                            
                            <!-- Кнопка проверки -->
                            <div class="text-center mt-4">
                                <button type="button" class="btn btn-check-answers"
                                        onclick="submitQuiz(${quiz.id})">
                                    <i class="bi bi-check2-circle me-2"></i>
                                    Проверить ответы
                                </button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        `);
        
        accordion.append(accordionItem);
    });
}

/**
 * Генерирует HTML для вопросов теста
 */
function generateQuestionsHTML(questions) {
    let html = '';
    
    questions.forEach((question, questionIndex) => {
        html += `
            <div class="question-card">
                <h6 class="fw-bold mb-3">
                    <span class="badge bg-primary me-2">${questionIndex + 1}</span>
                    ${question.text}
                </h6>
                
                <div class="form-check mb-2">
                    <input class="form-check-input" type="radio" 
                           name="question${question.id}" 
                           id="q${question.id}_option1" value="1">
                    <label class="form-check-label" for="q${question.id}_option1">
                        ${question.option1}
                    </label>
                </div>
                
                <div class="form-check mb-2">
                    <input class="form-check-input" type="radio" 
                           name="question${question.id}" 
                           id="q${question.id}_option2" value="2">
                    <label class="form-check-label" for="q${question.id}_option2">
                        ${question.option2}
                    </label>
                </div>
        `;
        
        if (question.option3) {
            html += `
                <div class="form-check mb-2">
                    <input class="form-check-input" type="radio" 
                           name="question${question.id}" 
                           id="q${question.id}_option3" value="3">
                    <label class="form-check-label" for="q${question.id}_option3">
                        ${question.option3}
                    </label>
                </div>
            `;
        }
        
        if (question.option4) {
            html += `
                <div class="form-check mb-2">
                    <input class="form-check-input" type="radio" 
                           name="question${question.id}" 
                           id="q${question.id}_option4" value="4">
                    <label class="form-check-label" for="q${question.id}_option4">
                        ${question.option4}
                    </label>
                </div>
            `;
        }
        
        html += `</div>`;
    });
    
    return html;
}

/**
 * Отправляет ответы на проверку
 */
function submitQuiz(quizId) {
    // Собираем ответы из формы
    const form = $(`#quizForm${quizId}`);
    const answers = {};
    let answeredCount = 0;
    
    // Находим все radio-группы
    form.find('input[type="radio"]:checked').each(function() {
        const name = $(this).attr('name');
        const questionId = name.replace('question', '');
        const value = $(this).val();
        
        answers[questionId] = value;
        answeredCount++;
    });
    
    // Проверяем, что ответил на все вопросы
    const totalQuestions = form.find('.question-card').length;
    if (answeredCount < totalQuestions) {
        alert('Пожалуйста, ответьте на все вопросы перед проверкой!');
        return;
    }
    
    // Показываем индикатор загрузки
    const submitBtn = form.find('.btn-check-answers');
    const originalText = submitBtn.html();
    submitBtn.html('<span class="spinner-border spinner-border-sm me-2"></span>Проверяем...');
    submitBtn.prop('disabled', true);
    
    // Отправляем на сервер
    $.ajax({
        url: `/api/quizzes/${quizId}/submit`,
        type: 'POST',
        contentType: 'application/json',
        data: JSON.stringify({ answers: answers }),
        success: function(result) {
            // Восстанавливаем кнопку
            submitBtn.html(originalText);
            submitBtn.prop('disabled', false);
            
            // Показываем результаты
            if (window.showResults) {
                window.showResults(result);
            }
        },
        error: function(error) {
            console.error('Ошибка при проверке ответов:', error);
            alert('Произошла ошибка при проверке ответов. Пожалуйста, попробуйте снова.');
            
            // Восстанавливаем кнопку
            submitBtn.html(originalText);
            submitBtn.prop('disabled', false);
        }
    });
}