
package org.example.preprocessing;

import org.example.data.IrisData;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataStandardizer {

    public double[][] standardize(List<IrisData> data) {

        int rowCount = data.size();
        int columnCount = 4;

        double[][] standardizedData =
                new double[rowCount][columnCount];

        double[] means = new double[columnCount];
        double[] standardDeviations = new double[columnCount];

        // 1. Her özelliğin ortalamasını hesapla.
        for (IrisData iris : data) {

            means[0] += iris.getSepalLength();
            means[1] += iris.getSepalWidth();
            means[2] += iris.getPetalLength();
            means[3] += iris.getPetalWidth();
        }

        for (int j = 0; j < columnCount; j++) {
            means[j] /= rowCount;
        }

        // 2. Her özelliğin standart sapmasını hesapla.
        for (IrisData iris : data) {

            double[] values = {
                    iris.getSepalLength(),
                    iris.getSepalWidth(),
                    iris.getPetalLength(),
                    iris.getPetalWidth()
            };

            for (int j = 0; j < columnCount; j++) {

                double difference = values[j] - means[j];

                standardDeviations[j] +=
                        difference * difference;
            }
        }

        for (int j = 0; j < columnCount; j++) {

            standardDeviations[j] = Math.sqrt(
                    standardDeviations[j] / (rowCount - 1)
            );
        }

        // 3. Z-score standardizasyonunu uygula.
        for (int i = 0; i < rowCount; i++) {

            IrisData iris = data.get(i);

            double[] values = {
                    iris.getSepalLength(),
                    iris.getSepalWidth(),
                    iris.getPetalLength(),
                    iris.getPetalWidth()
            };

            for (int j = 0; j < columnCount; j++) {

                standardizedData[i][j] =
                        (values[j] - means[j])
                                / standardDeviations[j];
            }
        }

        System.out.println(
                "Veri standardizasyonu tamamlandı."
        );

        return standardizedData;
    }
}
