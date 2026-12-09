package ru.pokul.MySecondTestAppSpringBoot.service;

import org.springframework.http.ResponseEntity;
import ru.pokul.MySecondTestAppSpringBoot.model.Request;
import ru.pokul.MySecondTestAppSpringBoot.model.Response;

public interface ResponseService {

    /**
     * Формирует начальный (успешный) response на основании request.
     */
    Response createInitial(Request request);

    /**
     * Заполняет response данными об ошибке по типу исключения и возвращает ответ с нужным HTTP-статусом.
     */
    ResponseEntity<Response> createError(Response response, Exception e);

}
