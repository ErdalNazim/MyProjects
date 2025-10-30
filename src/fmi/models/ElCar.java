package fmi.models;

public class ElCar extends ACar {
    private int capacity;

    public ElCar(String brand, String model, int powEng, int capacity, float price) {
        super(brand, model, powEng, price);
        this.capacity = capacity;
    }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    @Override
    public String toFileFormat() {
        return "ELECTRIC_CAR " + getBrand() + ", " + getModel() + ", " + getPowEng() + "KW, " +
                capacity + "Ah, " + getPrice() + " euro";
    }
}
