package ru.pokul.MySecondTestAppSpringBoot.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ru.pokul.MySecondTestAppSpringBoot.model.Request;
import ru.pokul.MySecondTestAppSpringBoot.model.Response;
import ru.pokul.MySecondTestAppSpringBoot.service.AnnualBonusService;
import ru.pokul.MySecondTestAppSpringBoot.service.ModifyResponseService;
import ru.pokul.MySecondTestAppSpringBoot.service.ResponseService;
import ru.pokul.MySecondTestAppSpringBoot.service.ValidationService;

import javax.validation.Valid;
import java.time.Year;

@Slf4j
@RestController
public class MyController {

    private final ValidationService validationService;
    private final ModifyResponseService modifyResponseService;
    private final AnnualBonusService annualBonusService;
    private final ResponseService responseService;

    @Autowired
    public MyController(ValidationService validationService,
                        @Qualifier("ModifySystemTimeResponseService") ModifyResponseService modifyResponseService,
                        AnnualBonusService annualBonusService,
                        ResponseService responseService) {
        this.validationService = validationService;
        this.modifyResponseService = modifyResponseService;
        this.annualBonusService = annualBonusService;
        this.responseService = responseService;
    }

    @PostMapping(value = "/feedback")
    public ResponseEntity<Response> feedback(@Valid @RequestBody Request request,
                                             BindingResult bindingResult) {
        log.info("request: {}", request);
        Response response = responseService.createInitial(request);

        try {
            validationService.isValid(bindingResult);
            validationService.checkSupported(request);

            int year = Year.now().getValue();
            response.setAnnualBonus(annualBonusService.calculate(request.getPosition(),
                    request.getSalary(), request.getBonus(), request.getWorkDays(), year));
            if (request.getPosition().isManager()) {
                response.setQuarterlyBonus(annualBonusService.calculateQuarterly(request.getPosition(),
                        request.getSalary(), request.getBonus(), request.getWorkDays(), year));
            }
        } catch (Exception e) {
            return responseService.createError(response, e);
        }

        modifyResponseService.modify(response);
        log.info("Итоговый response: {}", response);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
