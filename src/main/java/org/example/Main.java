
package org.example;

import org.example.service.PCAAnalysisService;
import org.example.metrics.PerformanceMetrics;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Bean
    public CommandLineRunner run(
            PCAAnalysisService analysisService,
            PerformanceMetrics performanceMetrics) {

        return args -> {

            // PCA analizini gerçekleştir
            analysisService.runAnalysis();

            // Analiz tamamlandıktan sonra performans raporunu yazdır
            performanceMetrics.printReport();
        };
    }
}
