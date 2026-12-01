
package org.example.pca;

import org.springframework.stereotype.Component;

@Component
public class CovarianceCalculator {

    public double[][] calculate(double[][] data) {

        int rowCount = data.length;
        int columnCount = data[0].length;

        double[][] covarianceMatrix =
                new double[columnCount][columnCount];

        // Her sütun çiftinin kovaryansını hesapla.
        for (int i = 0; i < columnCount; i++) {

            for (int j = 0; j < columnCount; j++) {

                double sum = 0;

                for (int k = 0; k < rowCount; k++) {

                    sum += data[k][i] * data[k][j];

                }

                covarianceMatrix[i][j] =
                        sum / (rowCount - 1);
            }
        }

        System.out.println(
                "Kovaryans matrisi başarıyla hesaplandı."
        );

        return covarianceMatrix;
    }
}
