package com.example.framework.handler;

import com.example.framework.exception.BusinessException;
import com.example.framework.result.ErrorCode;
import com.example.framework.result.R;
import jakarta.validation.ConstraintViolationException;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public R<Void> handleBusinessException(BusinessException e) {
        return R.fail(e.getCode(), e.getMessage());
    }

    @ExceptionHandler({MethodArgumentNotValidException.class, BindException.class})
    public R<Void> handleBindException(Exception e) {
        FieldError fieldError = null;
        if (e instanceof MethodArgumentNotValidException ex && ex.getBindingResult().getFieldError() != null) {
            fieldError = ex.getBindingResult().getFieldError();
        }
        if (e instanceof BindException ex && ex.getBindingResult().getFieldError() != null) {
            fieldError = ex.getBindingResult().getFieldError();
        }
        String msg = fieldError != null ? fieldError.getDefaultMessage() : ErrorCode.VALIDATION_ERROR.getMsg();
        return R.fail(ErrorCode.VALIDATION_ERROR, msg);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public R<Void> handleConstraintViolationException(ConstraintViolationException e) {
        String msg = e.getMessage();
        return R.fail(ErrorCode.VALIDATION_ERROR, msg);
    }

    @ExceptionHandler(Exception.class)
    public R<Void> handleException(Exception e) {
        return R.fail(ErrorCode.SYSTEM_ERROR);
    }
}

