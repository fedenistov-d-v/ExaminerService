package pro.sky.java.course2.examinerservice.service;

import org.springframework.stereotype.Service;
import pro.sky.java.course2.examinerservice.domain.Question;

import java.util.ArrayList;

@Service
public class StorageJavaQuestionsService {
    private final ArrayList<Question> questionsList;

    public StorageJavaQuestionsService() {
        this.questionsList = new ArrayList<>();
        storageQuestions();
    }

    public void storageQuestions() {
        questionsList.add(new Question(
                "Что такое Класс?",
                "это шаблон объектов, определяющий переменные и методы, которые могут быть использованы " +
                        "объектами этого класса."));
        questionsList.add(new Question(
                "Что такое ООП?",
                "стиль программирования, основанный на описании элементов программы в виде объектов."));
        questionsList.add(new Question(
                "Что такое Объект?",
                "это экземпляр класса, которому можно посылать команды и который может на эти команды " +
                        "реагировать, используя свои данные."));
        questionsList.add(new Question(
                "Что такое Метод?",
                "блок кода, который выполняет определенную функцию и позволяет использовать себя снова " +
                        "и снова в нескольких местах — без необходимости писать один и тот же код."));
        questionsList.add(new Question(
                "Что такое Конструктор?",
                "это специальный метод класса. Он может задавать атрибуты объектов класса при их создании " +
                        "и конкретные значения этих атрибутов."));
        questionsList.add(new Question(
                "Что такое Инкапсуляция?",
                "это свойство системы, позволяющее объединить данные и методы, работающие с ними в классе, " +
                        "и скрыть детали реализации от пользователя."));
        questionsList.add(new Question(
                "Что такое Наследование?",
                "это свойство системы, позволяющее описать новый класс на основе уже существующего с частично " +
                        "или полностью заимствующейся функциональностью."));
        questionsList.add(new Question(
                "Что такое Полиморфизм?",
                "это возможность объектов с одинаковой спецификацией иметь различную реализацию и по-разному " +
                        "себя вести."));
        questionsList.add(new Question(
                "Как применяется инкапсуляция?",
                "Инкапсуляция не просто скрывает данные ото всех — она регулирует доступ к этим данным."));
        questionsList.add(new Question(
                "Что такое Модификаторы доступа?",
                "это специальные ключевые слова, которые показывают, кому нельзя, а кому можно пользоваться " +
                        "данными."));
        questionsList.add(new Question(
                "Модификатор public?",
                "публичный доступ. Означает, что данные доступны в любой точке программы."));
        questionsList.add(new Question(
                "Модификатор доступа default?",
                "доступ по умолчанию. Выставляется сам, если мы не указываем модификатор доступа вручную. " +
                        "Данные с этим модификатором видны в пределах папки (пакета)."));
        questionsList.add(new Question(
                "Модификатор protected?",
                "защищенный доступ. Устанавливает видимость, аналогичную модификатору default, только доступ " +
                        "распространяется на классы-наследники."));
        questionsList.add(new Question(
                "Модификатор private?",
                "приватный доступ. Данные, помеченные этим модификатором доступа, видны только внутри класса."));
        questionsList.add(new Question(
                "Что такое Геттер?",
                "это метод, с помощью которого мы получаем значение свойства объекта (переменной, поля)."));
        questionsList.add(new Question(
                "Что такое Сеттер?",
                "это метод, с помощью которого мы меняем или задаем значение свойства объекта."));
        questionsList.add(new Question(
                "Что такое пакет?",
                "Пакеты очень похожи на папки в файловой системе. По сути, это и есть папки для хранения " +
                        "классов или файлов в программе."));
    }

    public int addQuestionsIn(QuestionService service) {
        for (Question question : questionsList) {
            service.add(question);
        }
        return questionsList.size();
    }
}
