package ru.pokul.MySecondTestAppSpringBoot.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import ru.pokul.MySecondTestAppSpringBoot.model.Request;
import ru.pokul.MySecondTestAppSpringBoot.model.Systems;

@Slf4j
@Service("ModifySystemNameRequestService")
public class ModifySystemNameRequestService implements ModifyRequestService {

    @Value("${service2.url}")
    private String service2Url;

    @Override
    public void modify(Request request, long receivedAtMillis) {
        request.setSystemName(Systems.ERP);
        log.info("Сервис 1 изменил systemName: {}", request.getSystemName());

        HttpHeaders headers = new HttpHeaders();
        headers.add("X-Service1-Received-At", String.valueOf(receivedAtMillis));
        HttpEntity<Request> httpEntity = new HttpEntity<>(request, headers);

        log.info("Сервис 1 отправляет request в Сервис 2: {}", request);
        try {
            ResponseEntity<String> answer = new RestTemplate().exchange(
                    service2Url,
                    HttpMethod.POST,
                    httpEntity,
                    new ParameterizedTypeReference<String>() {
                    });
            log.info("Ответ Сервиса 2: {} {}", answer.getStatusCodeValue(), answer.getBody());
        } catch (Exception e) {
            log.error("Не удалось отправить request в Сервис 2: {}", e.getMessage());
        }
    }

}
