
package org.example.visualization;

import org.example.data.IrisData;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;
import org.springframework.stereotype.Component;

import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.util.List;

@Component
public class PCAVisualizer {

    public void saveScatterPlot(double[][] reducedData,
                                List<IrisData> irisData) {

        XYSeries setosa = new XYSeries("Iris-setosa");
        XYSeries versicolor = new XYSeries("Iris-versicolor");
        XYSeries virginica = new XYSeries("Iris-virginica");

        for (int i = 0; i < reducedData.length; i++) {

            double pc1 = reducedData[i][0];
            double pc2 = reducedData[i][1];

            String species = irisData.get(i).getSpecies();

            switch (species) {
                case "Iris-setosa":
                    setosa.add(pc1, pc2);
                    break;

                case "Iris-versicolor":
                    versicolor.add(pc1, pc2);
                    break;

                case "Iris-virginica":
                    virginica.add(pc1, pc2);
                    break;

                default:
                    throw new IllegalArgumentException(
                            "Bilinmeyen çiçek türü: " + species
                    );
            }
        }

        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(setosa);
        dataset.addSeries(versicolor);
        dataset.addSeries(virginica);

        JFreeChart chart = ChartFactory.createScatterPlot(
                "Iris Veri Seti - PCA Sonuçları",
                "Birinci Temel Bileşen (PC1)",
                "İkinci Temel Bileşen (PC2)",
                dataset,
                PlotOrientation.VERTICAL,
                true,
                true,
                false
        );

        XYPlot plot = chart.getXYPlot();

        XYLineAndShapeRenderer renderer =
                new XYLineAndShapeRenderer(false, true);

        renderer.setSeriesPaint(0, Color.BLUE);
        renderer.setSeriesPaint(1, Color.GREEN);
        renderer.setSeriesPaint(2, Color.ORANGE);

        plot.setRenderer(renderer);

        try {
            ChartUtils.saveChartAsPNG(
                    new File("pca-result.png"),
                    chart,
                    1000,
                    700
            );

            System.out.println("PCA grafiği başarıyla oluşturuldu: pca-result.png");

        } catch (IOException e) {
            throw new RuntimeException("PCA grafiği kaydedilemedi.", e);
        }
    }
}
