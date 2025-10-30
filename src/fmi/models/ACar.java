package fmi.models;

public abstract class ACar {
    private String brand;
    private String model;
    private float price;
    private int powEng;

    public ACar(String brand, String model, int powEng, float price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.powEng = powEng;
    }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public float getPrice() { return price; }
    public void setPrice(float price) { this.price = price; }

    public int getPowEng() { return powEng; }
    public void setPowEng(int powEng) { this.powEng = powEng; }

    public abstract String toFileFormat();

    @Override
    public String toString() {
        return toFileFormat();
    }
}
