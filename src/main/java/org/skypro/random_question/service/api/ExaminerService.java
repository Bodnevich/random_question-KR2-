package org.skypro.random_question.service.api;

import java.util.Collection;

public interface ExaminerService {
    Collection<Question> getQuestions (int amount);
}
