
package org.example.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.core.annotation.Order;

@Aspect
@Component
@Order(4)
public class ValidationAspect {

    @Before("execution(public * org.example.preprocessing.DataStandardizer.standardize(..))")
    public void validateInputData(JoinPoint joinPoint) {

        Object[] arguments = joinPoint.getArgs();

        if (arguments.length == 0 || arguments[0] == null) {
            throw new IllegalArgumentException(
                    "Hata: Standartlaştırma için veri bulunamadı."
            );
        }

        if (!(arguments[0] instanceof java.util.List<?> data)) {
            throw new IllegalArgumentException(
                    "Hata: Geçersiz veri tipi."
            );
        }

        if (data.isEmpty()) {
            throw new IllegalArgumentException(
                    "Hata: Veri listesi boş olamaz."
            );
        }

        System.out.println(
                "[VALIDATION] Veri kontrolü başarılı. Kayıt sayısı: "
                        + data.size()
        );
    }
}
