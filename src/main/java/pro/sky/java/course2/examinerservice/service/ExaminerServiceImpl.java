package pro.sky.java.course2.examinerservice.service;

import org.springframework.stereotype.Service;
import pro.sky.java.course2.examinerservice.domain.Question;
import pro.sky.java.course2.examinerservice.exceptions.InvalidParameterException;
import pro.sky.java.course2.examinerservice.exceptions.ServerErrorException;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Service
public class ExaminerServiceImpl implements ExaminerService{
    private final QuestionService questionService;

    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        if (amount > questionService.getAll().size())
            throw new ServerErrorException("Нет такого количества вопросов.");
        if (amount < 1)
            throw new InvalidParameterException("Неверный параметр.");
        List<Question> questions = new ArrayList<>();
        Question randomQuestion = questionService.getRandomQuestion();
        questions.add(randomQuestion);
        amount -= 1;
        while (amount > 0){
            randomQuestion = questionService.getRandomQuestion();
            if (!questions.contains(randomQuestion)){
                questions.add(randomQuestion);
                amount -= 1;
            }
        }
        return questions;
    }
}
