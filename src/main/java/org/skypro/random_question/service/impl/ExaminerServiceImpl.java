package org.skypro.random_question.service.impl;

import org.skypro.random_question.domain.Question;
import org.skypro.random_question.service.api.ExaminerService;
import org.skypro.random_question.service.api.QuestionService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Service
public class ExaminerServiceImpl implements ExaminerService {
    private final QuestionService questionService;

    public  ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Количество вопросов только положительное количество");
        }
        if (amount > questionService.getAll().size()) {
            throw new IllegalArgumentException("Запросите меньше вопросов");
        }

        Set<Question> result = new HashSet<>();
        while (result.size() < amount) {
            result.add(questionService.getRandomQuestion());
        }
        return result;
    }
}
