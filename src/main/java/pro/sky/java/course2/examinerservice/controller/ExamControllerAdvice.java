package pro.sky.java.course2.examinerservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import pro.sky.java.course2.examinerservice.exceptions.NotFoundException;
import pro.sky.java.course2.examinerservice.exceptions.ServerErrorException;

@ControllerAdvice
public class ExamControllerAdvice {
    @ExceptionHandler(ServerErrorException.class)
    public ResponseEntity serverErrorException(ServerErrorException e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity NotFoundException(NotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }
}
