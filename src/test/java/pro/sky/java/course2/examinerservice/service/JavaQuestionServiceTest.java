package pro.sky.java.course2.examinerservice.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pro.sky.java.course2.examinerservice.domain.Question;
import pro.sky.java.course2.examinerservice.exceptions.InvalidParameterException;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class JavaQuestionServiceTest {
    private final JavaQuestionService service = new JavaQuestionService(new HashSet<>(), new RandomForSpring());

    @Test
    public void whenAddStrings_thenCallAdd() {
        String stringQuestion = "Aaa";
        String stringAnswer = "Bbb";

        Question result = service.add(stringQuestion, stringAnswer);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(new Question(stringQuestion, stringAnswer), result);
        Assertions.assertTrue(service.getAll().contains(result));
    }

    @Test
    public void whenAddQuestion_thenCallAdd() {
        String stringQuestion = "Aaa?";
        String stringAnswer = "Bbb!";
        Question question = new Question(stringQuestion, stringAnswer);

        Question result = service.add(question);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(new Question(stringQuestion, stringAnswer), result);
        Assertions.assertTrue(service.getAll().contains(result));
    }

    @Test
    public void givenNonExistentQuestion_whenRemove_thenException() {
        InvalidParameterException thrown = assertThrows(InvalidParameterException.class,
                () -> service.remove(new Question("aaa", "bbb")));
        assertTrue(thrown.getMessage().contains("Вопрос не удалён"));
    }

    @Test
    public void givenExistentQuestion_whenRemove_thenCallRemove() {
        String stringQuestion = "Aaa?";
        String stringAnswer = "Bbb!";
        Question question = new Question(stringQuestion, stringAnswer);
        service.add(question);

        Question result = service.remove(question);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(new Question(stringQuestion, stringAnswer), result);
        Assertions.assertFalse(service.getAll().contains(result));
    }

    @Test
    public void givenQuestions_whenGetAll_thenServicesIsNotEmpty() {
        Question question1 = new Question("1-question", "1-answer");
        Question question2 = new Question("2-question", "2-answer");
        service.add(question1);
        service.add(question2);

        Set<Question> result1 = (Set<Question>) service.getAll();

        Set<Question> result2 = new HashSet<>();
        result2.add(question1);
        result2.add(question2);

        Assertions.assertNotNull(result1);
        assertEquals(result1, result2);
    }

    @Test
    public void given_whenGetRandomQuestion_then() {
        Question question1 = new Question("1-question", "1-answer");
        Question question2 = new Question("2-question", "2-answer");
        Question question3 = new Question("3-question", "3-answer");
        service.add(question1);
        service.add(question2);
        service.add(question3);

        Question question = service.getRandomQuestion();

        Set<Question> result2 = new HashSet<>();
        result2.add(question1);
        result2.add(question2);
        result2.add(question3);

        Assertions.assertNotNull(question);
        Assertions.assertTrue(result2.contains(question));
    }
}
