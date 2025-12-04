package pro.sky.java.course2.examinerservice.controller;

import org.springframework.web.bind.annotation.*;
import pro.sky.java.course2.examinerservice.domain.Question;
import pro.sky.java.course2.examinerservice.service.StorageJavaQuestionsService;
import pro.sky.java.course2.examinerservice.service.JavaQuestionService;
import pro.sky.java.course2.examinerservice.service.QuestionService;

import java.util.Collection;

@RestController
@RequestMapping("/exam/java")
public class JavaQuestionController {
    private final QuestionService service;
    private final StorageJavaQuestionsService storageJavaQuestionsService;

    public JavaQuestionController(JavaQuestionService service,
                                  StorageJavaQuestionsService storageJavaQuestionsService) {
        this.service = service;
        this.storageJavaQuestionsService = storageJavaQuestionsService;
    }

    @GetMapping("/add")
    public Question addQuestion(@RequestParam("question") String question, @RequestParam("answer") String answer) {
        return service.add(question, answer);
    }

    @GetMapping("/remove")
    public Question removeQuestion(@RequestParam("question") String question, @RequestParam("answer") String answer) {
        return service.remove(new Question(question, answer));
    }

    @GetMapping()
    public Collection<Question> getQuestions() {
        return service.getAll();
    }

    @GetMapping("/example")
    public String addExample() {
        return "Добавлено " + storageJavaQuestionsService.addQuestionsIn(service) + " вопросов.";
    }

    @GetMapping("/java/find")
    public String findQuestions(String question) {
        return "findQuestions: " + question;
    }

    @PostMapping
    public String addExampleTwo() {
        storageJavaQuestionsService.addQuestionsIn(service);
        return "Добавлены вопросы";
    }
}
