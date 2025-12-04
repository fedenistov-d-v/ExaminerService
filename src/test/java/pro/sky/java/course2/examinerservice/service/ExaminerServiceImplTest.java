package pro.sky.java.course2.examinerservice.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pro.sky.java.course2.examinerservice.domain.Question;
import pro.sky.java.course2.examinerservice.exceptions.InvalidParameterException;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ExaminerServiceImplTest {
    private final QuestionService questionService = new JavaQuestionService(new HashSet<>(), new RandomForSpring());
    private final ExaminerServiceImpl examinerService = new ExaminerServiceImpl(questionService);

    @BeforeEach
    public void storageQuestionService() {
        questionService.add(new Question("1-question", "1-answer"));
        questionService.add(new Question("2-question", "2-answer"));
        questionService.add(new Question("3-question", "3-answer"));
        questionService.add(new Question("4-question", "4-answer"));
        questionService.add(new Question("5-question", "5-answer"));
        questionService.add(new Question("6-question", "6-answer"));
    }

    @Test
    public void givenBigAmount_whenGetQuestions_thenException() {
        int bigAmount = 7;
        InvalidParameterException thrown = assertThrows(InvalidParameterException.class,
                () -> examinerService.getQuestions(bigAmount));
        assertTrue(thrown.getMessage().contains("Нет такого количества вопросов"));
    }

    @Test
    public void givenSmallAmount_whenGetQuestions_thenException() {
        int smallAmount = 0;
        InvalidParameterException thrown = assertThrows(InvalidParameterException.class,
                () -> examinerService.getQuestions(smallAmount));
        assertTrue(thrown.getMessage().contains("Неверный параметр"));
    }

    @Test
    public void givenGoodAmount_whenGetQuestions_thenException() {
        int goodAmount = 6;

        Set<Question> result = new HashSet<>(examinerService.getQuestions(goodAmount));

        Assertions.assertEquals(goodAmount, result.size());
    }
}
