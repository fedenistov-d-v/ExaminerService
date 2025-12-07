package pro.sky.java.course2.examinerservice.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import pro.sky.java.course2.examinerservice.domain.Question;
import pro.sky.java.course2.examinerservice.exceptions.InvalidParameterException;
import pro.sky.java.course2.examinerservice.exceptions.ServerErrorException;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class ExaminerServiceImplTest {
    private final QuestionService questionService = new JavaQuestionService(new HashSet<>(), new RandomForSpring());
    private final ExaminerServiceImpl examinerService = new ExaminerServiceImpl(questionService);

    @Test
    public void givenBigAmount_whenGetQuestions_thenException() {
        int bigAmount = 18;
        ServerErrorException thrown = assertThrows(ServerErrorException.class,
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
        int goodAmount = 17;

        Set<Question> result = new HashSet<>(examinerService.getQuestions(goodAmount));

        Assertions.assertEquals(goodAmount, result.size());
    }
}
