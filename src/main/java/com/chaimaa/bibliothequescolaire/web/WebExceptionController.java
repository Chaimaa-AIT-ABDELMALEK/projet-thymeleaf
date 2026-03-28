package com.chaimaa.bibliothequescolaire.web;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice(basePackages = "com.chaimaa.bibliothequescolaire.web")
public class WebExceptionController {

    @ExceptionHandler({EntityNotFoundException.class, IllegalStateException.class, IllegalArgumentException.class})
    public String handleWebExceptions(RuntimeException ex, Model model) {
        model.addAttribute("message", ex.getMessage());
        return "error-custom";
    }
}
