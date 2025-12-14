package org.skypro.random_question.service;

import org.junit.jupiter.api.Test;
import org.skypro.random_question.domain.Question;
import org.skypro.random_question.service.impl.JavaQuestionService;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class JavaQuestionServiceTest {
    private final JavaQuestionService javaQuestionService = new JavaQuestionService();

    @Test
    void testAddQuestion() {
        Question question = javaQuestionService.add("Что такое математика?", "Предмет, который изучает числа");
        assertNotNull(question);
        assertEquals("Что такое математика?", question.getQuestion());
        assertEquals("Предмет, который изучает числа", question.getAnswer());
    }

    @Test
    void testRemoveQuestion() {
        Question question = new Question("Что такое математика?", "Предмет, который изучает числа");
        javaQuestionService.add(question);

        Question removed = javaQuestionService.remove(question);
        assertNotNull(removed);
        assertEquals(question, removed);
    }

    @Test
    void testGetAllQuestions() {
        javaQuestionService.add("Вопрос 1", "Ответ 1");
        javaQuestionService.add("Вопрос 2", "Ответ 2");

        Collection<Question> allQuestions = javaQuestionService.getAll();
        assertEquals(2, allQuestions.size());
    }

    @Test
    void testGetRandomQuestion() {
        javaQuestionService.add("Вопрос 1", "Ответ 1");
        javaQuestionService.add("Вопрос 2", "Ответ 2");
        javaQuestionService.add("Вопрос 3", "Ответ 3");

        Question randomQuestion = javaQuestionService.getRandomQuestion();
        assertNotNull(randomQuestion);
    }
}