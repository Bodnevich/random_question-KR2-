package org.skypro.random_question.service.api;

import org.skypro.random_question.domain.Question;

import java.util.Collection;

public interface QuestionService {
    Question add(String question, String answer);
    Question add(Question question);
    Question remove (Question question);
    Collection<Question> getAll();
    Question getRandomQuestion();
}
