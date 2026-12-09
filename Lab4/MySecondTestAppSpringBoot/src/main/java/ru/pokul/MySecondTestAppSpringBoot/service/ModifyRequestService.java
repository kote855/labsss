package ru.pokul.MySecondTestAppSpringBoot.service;

import ru.pokul.MySecondTestAppSpringBoot.model.Request;

public interface ModifyRequestService {

    void modify(Request request, long receivedAtMillis);

}
