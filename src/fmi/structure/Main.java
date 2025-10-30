package fmi.structure;

import java.io.*;
import java.util.*;
import fmi.models.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Catalogue catalogue = new Catalogue();

        System.out.print("Enter file name (e.g. mobility.txt): ");
        String fileName = sc.nextLine();

        loadFromFile(fileName, catalogue);

        boolean running = true;
        while (running) {
            System.out.println("\nPlease make your choice:");
            System.out.println("1 - Show the entire Mobility4You catalogue");
            System.out.println("2 - Add a new electric car");
            System.out.println("3 - Add a new gas-powered car");
            System.out.println("4 - Add a new hybrid car");
            System.out.println("5 - Show catalogue sorted by car-type");
            System.out.println("6 - Show catalogue sorted by brand");
            System.out.println("7 - Write to file");
            System.out.println("8 - Stop the program");
            System.out.print("Your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    catalogue.printCatalogue();
                    break;
                case 2:
                    catalogue.addCar(readElectricCar(sc));
                    break;
                case 3:
                    catalogue.addCar(readGasCar(sc));
                    break;
                case 4:
                    catalogue.addCar(readHybridCar(sc));
                    break;
                case 5:
                    catalogue.sortByType();
                    catalogue.printCatalogue();
                    break;
                case 6:
                    catalogue.sortByBrand();
                    catalogue.printCatalogue();
                    break;
                case 7:
                    writeToFile(fileName, catalogue);
                    System.out.println("File saved.");
                    break;
                case 8:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }

    private static void loadFromFile(String fileName, Catalogue catalogue) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                parseLine(line, catalogue);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    private static void parseLine(String line, Catalogue catalogue) {
        String[] parts = line.split(" ", 2);
        String type = parts[0];
        String[] data = parts[1].split(", ");
        try {
            switch (type) {
                case "ELECTRIC_CAR":
                    catalogue.addCar(new ElCar(
                            data[0], data[1],
                            Integer.parseInt(data[2].replace("KW", "")),
                            Integer.parseInt(data[3].replace("Ah", "")),
                            Float.parseFloat(data[4].replace(" euro", ""))
                    ));
                    break;
                case "GAS_CAR":
                    catalogue.addCar(new GasCar(
                            data[0], data[1],
                            Float.parseFloat(data[2].replace("L", "")),
                            Integer.parseInt(data[3].replace("KW", "")),
                            Float.parseFloat(data[4].replace(" euro", ""))
                    ));
                    break;
                case "HYBRID_CAR":
                    catalogue.addCar(new HybCar(
                            data[0], data[1],
                            Float.parseFloat(data[2].replace("L", "")),
                            Integer.parseInt(data[3].replace("KW", "")),
                            Integer.parseInt(data[4].replace("Ah", "")),
                            Float.parseFloat(data[5].replace(" euro", ""))
                    ));
                    break;
            }
        } catch (Exception e) {
            System.out.println("Error parsing line: " + line);
        }
    }

    private static ElCar readElectricCar(Scanner sc) {
        System.out.print("Brand: "); String brand = sc.nextLine();
        System.out.print("Model: "); String model = sc.nextLine();
        System.out.print("Power (KW): "); int pow = sc.nextInt();
        System.out.print("Battery capacity (Ah): "); int cap = sc.nextInt();
        System.out.print("Price (euro): "); float price = sc.nextFloat();
        sc.nextLine();
        return new ElCar(brand, model, pow, cap, price);
    }

    private static GasCar readGasCar(Scanner sc) {
        System.out.print("Brand: "); String brand = sc.nextLine();
        System.out.print("Model: "); String model = sc.nextLine();
        System.out.print("Engine displacement (L): "); float eng = sc.nextFloat();
        System.out.print("Power (KW): "); int pow = sc.nextInt();
        System.out.print("Price (euro): "); float price = sc.nextFloat();
        sc.nextLine();
        return new GasCar(brand, model, eng, pow, price);
    }

    private static HybCar readHybridCar(Scanner sc) {
        System.out.print("Brand: "); String brand = sc.nextLine();
        System.out.print("Model: "); String model = sc.nextLine();
        System.out.print("Engine displacement (L): "); float eng = sc.nextFloat();
        System.out.print("Power (KW): "); int pow = sc.nextInt();
        System.out.print("Battery capacity (Ah): "); int cap = sc.nextInt();
        System.out.print("Price (euro): "); float price = sc.nextFloat();
        sc.nextLine();
        return new HybCar(brand, model, eng, pow, cap, price);
    }

    private static void writeToFile(String fileName, Catalogue catalogue) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            for (ACar car : catalogue.getList()) {
                pw.println(car.toFileFormat());
            }
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}
