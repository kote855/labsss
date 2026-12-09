package ru.pokul.MySecondTestAppSpringBoot.service;

import org.springframework.stereotype.Service;
import ru.pokul.MySecondTestAppSpringBoot.model.Response;

@Service
public interface ModifyResponseService {

    Response modify(Response response);

}
