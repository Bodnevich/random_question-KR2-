package org.skypro.random_question.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skypro.random_question.domain.Question;
import org.skypro.random_question.service.api.ExaminerService;
import org.skypro.random_question.service.api.QuestionService;
import org.skypro.random_question.service.impl.ExaminerServiceImpl;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ExaminerServiceImplTest {
    private QuestionService questionService;
    private ExaminerService examinerService;

    @BeforeEach
    void setUp() {
        questionService = mock(QuestionService.class);
        examinerService = new ExaminerServiceImpl(questionService);
    }

    @Test
    void testGetQuestionsValidAmount() {
        when(questionService.getAll()).thenReturn(java.util.Set.of(
                new Question("Q1", "A1"),
                new Question("Q2", "A2"),
                new Question("Q3", "A3")
        ));

        when(questionService.getRandomQuestion())
                .thenReturn(new Question("Q1", "A1"))
                .thenReturn(new Question("Q2", "A2"));

        Collection<Question> result = examinerService.getQuestions(2);
        assertEquals(2, result.size());
    }

    @Test
    void testGetQuestionsInvalidAmount() {
        when(questionService.getAll()).thenReturn(java.util.Set.of(
                new Question("Q1", "A1"),
                new Question("Q2", "A2")
        ));

        assertThrows(IllegalArgumentException.class,
                () -> examinerService.getQuestions(3));
    }

    @Test
    void testGetQuestionsZeroAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> examinerService.getQuestions(0));
    }
}
