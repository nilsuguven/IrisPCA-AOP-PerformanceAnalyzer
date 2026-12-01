
package org.example.data;

public class IrisData {

    // Çiçeğin dört sayısal özelliği
    private double sepalLength;
    private double sepalWidth;
    private double petalLength;
    private double petalWidth;

    // Çiçeğin türü
    private String species;

    // Constructor (Yapıcı metot)
    public IrisData(double sepalLength,
                    double sepalWidth,
                    double petalLength,
                    double petalWidth,
                    String species) {

        this.sepalLength = sepalLength;
        this.sepalWidth = sepalWidth;
        this.petalLength = petalLength;
        this.petalWidth = petalWidth;
        this.species = species;
    }

    // Getter metotları
    public double getSepalLength() {
        return sepalLength;
    }

    public double getSepalWidth() {
        return sepalWidth;
    }

    public double getPetalLength() {
        return petalLength;
    }

    public double getPetalWidth() {
        return petalWidth;
    }

    public String getSpecies() {
        return species;
    }
}
