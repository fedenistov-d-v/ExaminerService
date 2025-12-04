package pro.sky.java.course2.examinerservice.service;

import org.springframework.stereotype.Service;
import pro.sky.java.course2.examinerservice.domain.Question;
import pro.sky.java.course2.examinerservice.exceptions.InvalidParameterException;

import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {
    private final Set<Question> questions;
    private final RandomForSpring random;

    public JavaQuestionService(Set<Question> questions, RandomForSpring random) {
        this.questions = questions;
        this.random = random;
    }

    @Override
    public Question add(String question, String answer) {
        Question questionAdd = new Question(question, answer);
        questions.add(questionAdd);
        return questionAdd;
    }

    @Override
    public Question add(Question question) {
        questions.add(question);
        return question;
    }

    @Override
    public Question remove(Question question) {
        if (!questions.contains(question))
            throw new InvalidParameterException("Вопрос не удалён. Такой вопрос не найден.");
        questions.remove(question);
        return question;
    }

    @Override
    public Collection<Question> getAll() {
        return questions;
    }

    @Override
    public Question getRandomQuestion() {
        return questions.stream().toList().get(random.nextInt(questions.size()));
    }
}
