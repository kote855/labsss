package ru.pokul.MySecondTestAppSpringBoot.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import ru.pokul.MySecondTestAppSpringBoot.model.Request;

@Slf4j
@Service("ModifySourceRequestService")
public class ModifySourceRequestService implements ModifyRequestService {

    private final ModifyRequestService next;

    public ModifySourceRequestService(@Qualifier("ModifySystemNameRequestService") ModifyRequestService next) {
        this.next = next;
    }

    @Override
    public void modify(Request request, long receivedAtMillis) {
        request.setSource("Service 1");
        log.info("Сервис 1 изменил source: {}", request.getSource());
        next.modify(request, receivedAtMillis);
    }

}
