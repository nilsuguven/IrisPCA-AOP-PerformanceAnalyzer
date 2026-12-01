
package org.example.data;

import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Component
public class IrisDataLoader {

    public List<IrisData> loadData() {

        List<IrisData> data = new ArrayList<>();

        try (InputStream inputStream = getClass()
                .getResourceAsStream("/dataset/iris.csv")) {

            if (inputStream == null) {
                throw new IllegalStateException(
                        "iris.csv dosyası bulunamadı!"
                );
            }

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            inputStream,
                            StandardCharsets.UTF_8
                    )
            );

            String line;

            // Başlık satırını atla.
            reader.readLine();

            while ((line = reader.readLine()) != null) {

                if (line.isBlank()) {
                    continue;
                }

                String[] values = line.split(",");

                if (values.length != 5) {
                    throw new IllegalArgumentException(
                            "Hatalı veri satırı: " + line
                    );
                }

                double sepalLength = Double.parseDouble(values[0]);
                double sepalWidth = Double.parseDouble(values[1]);
                double petalLength = Double.parseDouble(values[2]);
                double petalWidth = Double.parseDouble(values[3]);

                String species = values[4];

                IrisData iris = new IrisData(
                        sepalLength,
                        sepalWidth,
                        petalLength,
                        petalWidth,
                        species
                );

                data.add(iris);
            }

        } catch (IOException e) {
            throw new RuntimeException(
                    "Veri seti okunurken hata oluştu!",
                    e
            );
        }

        if (data.size() != 150) {
            throw new IllegalStateException(
                    "150 kayıt bekleniyordu. Bulunan: "
                            + data.size()
            );
        }

        System.out.println(
                "Veri seti başarıyla yüklendi: "
                        + data.size() + " kayıt."
        );

        return data;
    }
}
