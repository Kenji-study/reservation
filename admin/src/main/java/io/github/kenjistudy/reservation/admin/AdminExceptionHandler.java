package io.github.kenjistudy.reservation.admin;

import io.github.kenjistudy.reservation.admin.menu.MenuNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class AdminExceptionHandler {
	@ExceptionHandler(MenuNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public String handleNotFound() {
		return "error/404";
	}
}
