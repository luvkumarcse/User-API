package com.luv.globalException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.luv.exception.UserNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@org.springframework.web.bind.annotation.ExceptionHandler(UserNotFoundException.class)
	public Map<String, Object> exceptionHandler(UserNotFoundException ex) {
		Map<String, Object> error = new HashMap<>();
		error.put("message", ex.getMessage());
		error.put("status", 404);
		return error;

	}

	@org.springframework.web.bind.annotation.ExceptionHandler(MethodArgumentNotValidException.class)
	public Map<String, Object> exceptionHandler(MethodArgumentNotValidException ex) {
		Map<String, Object> errors = new HashMap<>();
		List<FieldError> list = ex.getBindingResult().getFieldErrors();
		list.forEach(error -> {
			errors.put(error.getField(), error.getDefaultMessage());
		});
		return errors;
	}

}
