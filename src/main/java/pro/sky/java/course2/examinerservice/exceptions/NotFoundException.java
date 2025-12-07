package pro.sky.java.course2.examinerservice.exceptions;

public class NotFoundException extends IllegalArgumentException{
    public NotFoundException(String s) {
        super(s);
    }
}
