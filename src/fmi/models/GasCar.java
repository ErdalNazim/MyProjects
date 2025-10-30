package fmi.models;

public class GasCar extends ACar {
    private float engDis;

    public GasCar(String brand, String model, float engDis, int powEng, float price) {
        super(brand, model, powEng, price);
        this.engDis = engDis;
    }

    public float getEngDis() { return engDis; }
    public void setEngDis(float engDis) { this.engDis = engDis; }

    @Override
    public String toFileFormat() {
        return "GAS_CAR " + getBrand() + ", " + getModel() + ", " + engDis + "L, " +
                getPowEng() + "KW, " + getPrice() + " euro";
    }
}
