
package org.example.aspect;

import org.example.metrics.PerformanceMetrics;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.core.annotation.Order;

@Aspect
@Component
@Order(3)
public class PerformanceAspect {

    private final PerformanceMetrics performanceMetrics;

    public PerformanceAspect(PerformanceMetrics performanceMetrics) {
        this.performanceMetrics = performanceMetrics;
    }

    @Around("execution(public * org.example.data..*(..)) || " +
            "execution(public * org.example.preprocessing..*(..)) || " +
            "execution(public * org.example.pca..*(..)) || " +
            "execution(public * org.example.visualization..*(..)) || " +
            "execution(public * org.example.service..*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint)
            throws Throwable {

        long startTime = System.nanoTime();

        try {
            return joinPoint.proceed();

        } finally {
            long duration = System.nanoTime() - startTime;

            String methodName =
                    joinPoint.getSignature().getName();

            performanceMetrics.recordExecutionTime(
                    methodName,
                    duration
            );

            System.out.println(
                    "[PERFORMANCE] " + methodName
                            + " metodu " + duration
                            + " nanosaniyede tamamlandı."
            );
        }
    }
}
