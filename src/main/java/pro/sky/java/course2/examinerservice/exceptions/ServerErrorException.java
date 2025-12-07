package pro.sky.java.course2.examinerservice.exceptions;

public class ServerErrorException extends IllegalArgumentException{
    public ServerErrorException(String s) {
        super(s);
    }
}
