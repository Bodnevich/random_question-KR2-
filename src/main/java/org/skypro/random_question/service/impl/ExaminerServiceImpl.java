package org.skypro.random_question.service.impl;

import org.skypro.random_question.service.api.ExaminerService;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class ExaminerServiceImpl implements ExaminerService {
    @Override
    public Collection<Question> getQuestions(int amount) {
        return null;
    }
}
