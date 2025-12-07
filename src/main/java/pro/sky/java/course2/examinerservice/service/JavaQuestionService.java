package pro.sky.java.course2.examinerservice.service;

import org.springframework.stereotype.Service;
import pro.sky.java.course2.examinerservice.domain.Question;
import pro.sky.java.course2.examinerservice.exceptions.NotFoundException;

import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {
    private final Set<Question> questions;
    private final RandomForSpring random;

    public JavaQuestionService(Set<Question> questions, RandomForSpring random) {
        this.questions = questions;
        this.random = random;
        storageQuestions();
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
            throw new NotFoundException("Вопрос не удалён. Такой вопрос не найден.");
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

    public void storageQuestions() {
        questions.add(new Question(
                "Что такое Класс?",
                "это шаблон объектов, определяющий переменные и методы, которые могут быть использованы " +
                        "объектами этого класса."));
        questions.add(new Question(
                "Что такое ООП?",
                "стиль программирования, основанный на описании элементов программы в виде объектов."));
        questions.add(new Question(
                "Что такое Объект?",
                "это экземпляр класса, которому можно посылать команды и который может на эти команды " +
                        "реагировать, используя свои данные."));
        questions.add(new Question(
                "Что такое Метод?",
                "блок кода, который выполняет определенную функцию и позволяет использовать себя снова " +
                        "и снова в нескольких местах — без необходимости писать один и тот же код."));
        questions.add(new Question(
                "Что такое Конструктор?",
                "это специальный метод класса. Он может задавать атрибуты объектов класса при их создании " +
                        "и конкретные значения этих атрибутов."));
        questions.add(new Question(
                "Что такое Инкапсуляция?",
                "это свойство системы, позволяющее объединить данные и методы, работающие с ними в классе, " +
                        "и скрыть детали реализации от пользователя."));
        questions.add(new Question(
                "Что такое Наследование?",
                "это свойство системы, позволяющее описать новый класс на основе уже существующего с частично " +
                        "или полностью заимствующейся функциональностью."));
        questions.add(new Question(
                "Что такое Полиморфизм?",
                "это возможность объектов с одинаковой спецификацией иметь различную реализацию и по-разному " +
                        "себя вести."));
        questions.add(new Question(
                "Как применяется инкапсуляция?",
                "Инкапсуляция не просто скрывает данные ото всех — она регулирует доступ к этим данным."));
        questions.add(new Question(
                "Что такое Модификаторы доступа?",
                "это специальные ключевые слова, которые показывают, кому нельзя, а кому можно пользоваться " +
                        "данными."));
        questions.add(new Question(
                "Модификатор public?",
                "публичный доступ. Означает, что данные доступны в любой точке программы."));
        questions.add(new Question(
                "Модификатор доступа default?",
                "доступ по умолчанию. Выставляется сам, если мы не указываем модификатор доступа вручную. " +
                        "Данные с этим модификатором видны в пределах папки (пакета)."));
        questions.add(new Question(
                "Модификатор protected?",
                "защищенный доступ. Устанавливает видимость, аналогичную модификатору default, только доступ " +
                        "распространяется на классы-наследники."));
        questions.add(new Question(
                "Модификатор private?",
                "приватный доступ. Данные, помеченные этим модификатором доступа, видны только внутри класса."));
        questions.add(new Question(
                "Что такое Геттер?",
                "это метод, с помощью которого мы получаем значение свойства объекта (переменной, поля)."));
        questions.add(new Question(
                "Что такое Сеттер?",
                "это метод, с помощью которого мы меняем или задаем значение свойства объекта."));
        questions.add(new Question(
                "Что такое пакет?",
                "Пакеты очень похожи на папки в файловой системе. По сути, это и есть папки для хранения " +
                        "классов или файлов в программе."));
    }
}
