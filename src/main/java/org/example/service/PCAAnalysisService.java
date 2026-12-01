
package org.example.service;

import org.example.data.IrisData;
import org.example.data.IrisDataLoader;
import org.example.preprocessing.DataStandardizer;
import org.example.pca.CovarianceCalculator;
import org.example.pca.PCAProcessor;
import org.example.visualization.PCAVisualizer;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PCAAnalysisService {

    private final IrisDataLoader irisDataLoader;
    private final DataStandardizer dataStandardizer;
    private final CovarianceCalculator covarianceCalculator;
    private final PCAProcessor pcaProcessor;
    private final PCAVisualizer pcaVisualizer;

    public PCAAnalysisService(
            IrisDataLoader irisDataLoader,
            DataStandardizer dataStandardizer,
            CovarianceCalculator covarianceCalculator,
            PCAProcessor pcaProcessor,
            PCAVisualizer pcaVisualizer) {

        this.irisDataLoader = irisDataLoader;
        this.dataStandardizer = dataStandardizer;
        this.covarianceCalculator = covarianceCalculator;
        this.pcaProcessor = pcaProcessor;
        this.pcaVisualizer = pcaVisualizer;
    }

    public void runAnalysis() {

        // 1. Veri setini yükle
        List<IrisData> irisData = irisDataLoader.loadData();

        // 2. Verileri standartlaştır
        double[][] standardizedData =
                dataStandardizer.standardize(irisData);

        // 3. Kovaryans matrisini hesapla
        double[][] covarianceMatrix =
                covarianceCalculator.calculate(standardizedData);

        // 4. PCA işlemini gerçekleştir
        double[][] reducedData =
                pcaProcessor.reduceToTwoDimensions(
                        standardizedData,
                        covarianceMatrix
                );

        // 5. Sonuçları görselleştir
        pcaVisualizer.saveScatterPlot(reducedData, irisData);

        System.out.println("\nPCA analizi başarıyla tamamlandı.");
    }
}
