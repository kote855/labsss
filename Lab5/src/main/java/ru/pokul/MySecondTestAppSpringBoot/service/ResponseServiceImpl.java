package ru.pokul.MySecondTestAppSpringBoot.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import ru.pokul.MySecondTestAppSpringBoot.exception.UnsupportedCodeException;
import ru.pokul.MySecondTestAppSpringBoot.exception.ValidationFailedException;
import ru.pokul.MySecondTestAppSpringBoot.model.Codes;
import ru.pokul.MySecondTestAppSpringBoot.model.ErrorCodes;
import ru.pokul.MySecondTestAppSpringBoot.model.ErrorMessages;
import ru.pokul.MySecondTestAppSpringBoot.model.Request;
import ru.pokul.MySecondTestAppSpringBoot.model.Response;
import ru.pokul.MySecondTestAppSpringBoot.util.DateTimeUtil;

import java.util.Date;

@Slf4j
@Service
public class ResponseServiceImpl implements ResponseService {

    @Override
    public Response createInitial(Request request) {
        Response response = Response.builder()
                .uid(request.getUid())
                .operationUid(request.getOperationUid())
                .systemTime(DateTimeUtil.getCustomFormat().format(new Date()))
                .code(Codes.SUCCESS)
                .errorCode(ErrorCodes.EMPTY)
                .errorMessage(ErrorMessages.EMPTY)
                .build();
        log.info("Сформирован начальный response: {}", response);
        return response;
    }

    @Override
    public ResponseEntity<Response> createError(Response response, Exception e) {
        HttpStatus status;
        response.setCode(Codes.FAILED);
        if (e instanceof ValidationFailedException) {
            log.error("Ошибка валидации: {}", e.getMessage());
            response.setErrorCode(ErrorCodes.VALIDATION_EXCEPTION);
            response.setErrorMessage(ErrorMessages.VALIDATION);
            status = HttpStatus.BAD_REQUEST;
        } else if (e instanceof UnsupportedCodeException) {
            log.error("Неподдерживаемый код: {}", e.getMessage());
            response.setErrorCode(ErrorCodes.UNSUPPORTED_EXCEPTION);
            response.setErrorMessage(ErrorMessages.UNSUPPORTED);
            status = HttpStatus.BAD_REQUEST;
        } else {
            log.error("Непредвиденная ошибка: {}", e.getMessage());
            response.setErrorCode(ErrorCodes.UNKNOWN_EXCEPTION);
            response.setErrorMessage(ErrorMessages.UNKNOWN);
            status = HttpStatus.INTERNAL_SERVER_ERROR;
        }
        log.info("response с ошибкой: {}", response);
        return new ResponseEntity<>(response, status);
    }

}
