package ru.pokul.MySecondTestAppSpringBoot.service;

import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import ru.pokul.MySecondTestAppSpringBoot.exception.UnsupportedCodeException;
import ru.pokul.MySecondTestAppSpringBoot.exception.ValidationFailedException;
import ru.pokul.MySecondTestAppSpringBoot.model.Request;

@Service
public interface ValidationService {

    void isValid(BindingResult bindingResult) throws ValidationFailedException;

    void checkSupported(Request request) throws UnsupportedCodeException;

}
