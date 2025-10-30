package fmi.structure;

import java.util.*;
import fmi.models.ACar;

public class Catalogue {
    private ArrayList<ACar> list = new ArrayList<>();

    public void addCar(ACar car) { list.add(car); }

    public void printCatalogue() {
        for (ACar car : list) {
            System.out.println(car.toFileFormat());
        }
    }

    public void sortByBrand() {
        list.sort(Comparator.comparing(ACar::getBrand));
    }

    public void sortByType() {
        list.sort(Comparator.comparing(car -> car.getClass().getSimpleName()));
    }

    public ArrayList<ACar> getList() { return list; }
}
