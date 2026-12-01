
package org.example.pca;

import org.apache.commons.math3.linear.EigenDecomposition;
import org.apache.commons.math3.linear.MatrixUtils;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Comparator;

@Component
public class PCAProcessor {

    public double[][] reduceToTwoDimensions(
            double[][] standardizedData,
            double[][] covarianceMatrix) {

        // 1. Kovaryans matrisinin özdeğer ve özvektörlerini hesapla.
        EigenDecomposition decomposition =
                new EigenDecomposition(
                        MatrixUtils.createRealMatrix(covarianceMatrix)
                );

        int featureCount = covarianceMatrix.length;

        // 2. Özdeğerleri ve indekslerini al.
        Integer[] indices = new Integer[featureCount];

        for (int i = 0; i < featureCount; i++) {
            indices[i] = i;
        }

        // Özdeğerleri büyükten küçüğe sırala.
        Arrays.sort(indices, Comparator.comparingDouble(
                (Integer i) -> decomposition.getRealEigenvalue(i)
        ).reversed());

        // 3. En büyük iki özvektörü seç.
        double[][] principalComponents =
                new double[featureCount][2];

        double firstEigenvalue =
                decomposition.getRealEigenvalue(indices[0]);

        double secondEigenvalue =
                decomposition.getRealEigenvalue(indices[1]);

        for (int j = 0; j < 2; j++) {

            double[] eigenvector =
                    decomposition.getEigenvector(indices[j]).toArray();

            for (int i = 0; i < featureCount; i++) {
                principalComponents[i][j] = eigenvector[i];
            }
        }

        // 4. Verileri iki boyuta dönüştür.
        double[][] reducedData =
                new double[standardizedData.length][2];

        for (int i = 0; i < standardizedData.length; i++) {

            for (int j = 0; j < 2; j++) {

                for (int k = 0; k < featureCount; k++) {

                    reducedData[i][j] +=
                            standardizedData[i][k]
                                    * principalComponents[k][j];
                }
            }
        }

        // 5. Açıklanan varyans oranlarını hesapla.
        double totalVariance = 0;

        for (int i = 0; i < featureCount; i++) {
            totalVariance += decomposition.getRealEigenvalue(i);
        }

        double explainedVariance =
                (firstEigenvalue + secondEigenvalue)
                        / totalVariance;

        System.out.println("PCA işlemi tamamlandı.");

        System.out.printf(
                "İlk bileşenin özdeğeri: %.4f%n",
                firstEigenvalue
        );

        System.out.printf(
                "İkinci bileşenin özdeğeri: %.4f%n",
                secondEigenvalue
        );

        System.out.printf(
                "İlk iki bileşenin açıkladığı varyans: %.2f%%%n",
                explainedVariance * 100
        );

        return reducedData;
    }
}
