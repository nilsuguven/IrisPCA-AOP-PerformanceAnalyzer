
package org.example.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
public class ExceptionHandlingAspect {

    @Around("execution(public * org.example.data..*(..)) || " +
            "execution(public * org.example.preprocessing..*(..)) || " +
            "execution(public * org.example.pca..*(..)) || " +
            "execution(public * org.example.visualization..*(..)) || " +
            "execution(public * org.example.service..*(..))")
    public Object handleException(ProceedingJoinPoint joinPoint)
            throws Throwable {

        String methodName = joinPoint.getSignature().getName();

        try {
            return joinPoint.proceed();

        } catch (Exception exception) {

            System.err.println(
                    "[EXCEPTION] " + methodName
                            + " metodunda hata oluştu."
            );

            System.err.println(
                    "Hata açıklaması: " + exception.getMessage()
            );

            throw exception;
        }
    }
}
