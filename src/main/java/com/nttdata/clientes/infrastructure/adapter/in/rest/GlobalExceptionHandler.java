package com.nttdata.clientes.infrastructure.adapter.in.rest;

import com.nttdata.clientes.domain.exception.ClienteInvalidoException;
import com.nttdata.clientes.domain.exception.ClienteNoEncontradoException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.context.MessageSourceResolvable;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.util.stream.Collectors;

/** Convierte las excepciones en respuestas ProblemDetail (RFC 7807), sin stack trace. */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ClienteNoEncontradoException.class)
    public ProblemDetail noEncontrado(ClienteNoEncontradoException e) {
        return problema(HttpStatus.NOT_FOUND, "Cliente no encontrado", e.getMessage());
    }

    @ExceptionHandler(ClienteInvalidoException.class)
    public ProblemDetail invalido(ClienteInvalidoException e) {
        return problema(HttpStatus.BAD_REQUEST, "Datos invalidos", e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail cuerpoInvalido(MethodArgumentNotValidException e) {
        String detalle = e.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .sorted()
                .collect(Collectors.joining("; "));
        return problema(HttpStatus.BAD_REQUEST, "Datos invalidos", detalle);
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ProblemDetail parametroInvalido(HandlerMethodValidationException e) {
        String detalle = e.getAllErrors().stream()
                .map(MessageSourceResolvable::getDefaultMessage)
                .collect(Collectors.joining("; "));
        return problema(HttpStatus.BAD_REQUEST, "Parametro invalido", detalle);
    }

    /** Informa los parametros obligatorios que faltan en la solicitud. */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ProblemDetail parametroAusente(MissingServletRequestParameterException e) {
        return problema(HttpStatus.BAD_REQUEST, "Parametro invalido", e.getMessage());
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ProblemDetail restriccionInvalida(ConstraintViolationException e) {
        return problema(HttpStatus.BAD_REQUEST, "Parametro invalido", e.getMessage());
    }

    @ExceptionHandler(DuplicateKeyException.class)
    public ProblemDetail duplicado(DuplicateKeyException e) {
        return problema(HttpStatus.CONFLICT, "Email ya registrado", "Ya existe un cliente con ese email");
    }

    private static ProblemDetail problema(HttpStatus status, String titulo, String detalle) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(status, detalle);
        problema.setTitle(titulo);
        return problema;
    }
}
