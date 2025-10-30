package fmi.models;

public class HybCar extends ACar {
    private int capacity;
    private float engDis;

    public HybCar(String brand, String model, float engDis, int powEng, int capacity, float price) {
        super(brand, model, powEng, price);
        this.engDis = engDis;
        this.capacity = capacity;
    }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public float getEngDis() { return engDis; }
    public void setEngDis(float engDis) { this.engDis = engDis; }

    @Override
    public String toFileFormat() {
        return "HYBRID_CAR " + getBrand() + ", " + getModel() + ", " + engDis + "L, " +
                getPowEng() + "KW, " + capacity + "Ah, " + getPrice() + " euro";
    }
}
