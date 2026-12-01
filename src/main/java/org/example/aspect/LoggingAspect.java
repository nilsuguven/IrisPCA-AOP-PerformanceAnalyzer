
package org.example.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.core.annotation.Order;

@Aspect
@Component
@Order(2)
public class LoggingAspect {

    @Around("execution(public * org.example.data..*(..)) || " +
            "execution(public * org.example.preprocessing..*(..)) || " +
            "execution(public * org.example.pca..*(..)) || " +
            "execution(public * org.example.visualization..*(..)) || " +
            "execution(public * org.example.service..*(..))")
    public Object logMethodExecution(ProceedingJoinPoint joinPoint)
            throws Throwable {

        String methodName = joinPoint.getSignature().getName();

        System.out.println("[LOG] " + methodName + " metodu çağrılıyor.");

        try {
            Object result = joinPoint.proceed();

            System.out.println("[LOG] " + methodName + " metodu başarıyla tamamlandı.");

            return result;

        } catch (Throwable exception) {

            System.out.println("[LOG] " + methodName + " metodunda hata oluştu: "
                    + exception.getMessage());

            throw exception;
        }
    }
}
