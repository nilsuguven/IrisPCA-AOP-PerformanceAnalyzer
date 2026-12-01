
package org.example.metrics;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class PerformanceMetrics {

    private final Map<String, Long> executionTimes =
            new ConcurrentHashMap<>();

    public void recordExecutionTime(String methodName, long duration) {

        executionTimes.put(methodName, duration);
    }

    public Map<String, Long> getExecutionTimes() {

        return executionTimes;
    }

    public void printReport() {

        System.out.println("\n========== PERFORMANS RAPORU ==========");

        if (executionTimes.isEmpty()) {
            System.out.println("Henüz performans verisi bulunmuyor.");
            return;
        }

        for (Map.Entry<String, Long> entry : executionTimes.entrySet()) {

            double milliseconds = entry.getValue() / 1_000_000.0;

            System.out.printf(
                    "%s : %.4f ms%n",
                    entry.getKey(),
                    milliseconds
            );
        }

        System.out.println("=======================================\n");
    }
}
