package ru.pokul.MySecondTestAppSpringBoot.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import ru.pokul.MySecondTestAppSpringBoot.exception.UnsupportedCodeException;
import ru.pokul.MySecondTestAppSpringBoot.exception.ValidationFailedException;
import ru.pokul.MySecondTestAppSpringBoot.model.Request;

@Slf4j
@Service
public class RequestValidationService implements ValidationService {

    @Override
    public void isValid(BindingResult bindingResult) throws ValidationFailedException {
        if (bindingResult.hasErrors()) {
            String message = bindingResult.getFieldError().toString();
            log.error("Ошибка валидации request: {}", message);
            throw new ValidationFailedException(message);
        }
    }

    @Override
    public void checkSupported(Request request) throws UnsupportedCodeException {
        if ("123".equals(request.getUid())) {
            throw new UnsupportedCodeException("uid = 123 не поддерживается");
        }
    }

}
