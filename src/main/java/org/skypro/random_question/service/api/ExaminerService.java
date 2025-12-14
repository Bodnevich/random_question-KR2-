package org.skypro.random_question.service.api;

import org.skypro.random_question.domain.Question;

import java.util.Collection;

public interface ExaminerService {
    Collection<Question> getQuestions (int amount);
}
