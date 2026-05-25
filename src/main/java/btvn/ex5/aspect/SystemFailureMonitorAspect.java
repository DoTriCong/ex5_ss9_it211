package btvn.ex5.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Aspect
@Component
public class SystemFailureMonitorAspect {

    @AfterThrowing(
            pointcut = "execution(* btvn.ex5.service.OrderService.*(..))",
            throwing = "e"
    )
    public void monitorSystemFailure(Exception e) {

        try {

            // Gắn requestId
            MDC.put("requestId", UUID.randomUUID().toString());

            // In log lỗi duy nhất
            log.error("Hệ thống xảy ra lỗi: {}", e.getMessage(), e);

        } finally {

            // Xóa MDC tránh leak dữ liệu
            MDC.clear();

        }

    }

}