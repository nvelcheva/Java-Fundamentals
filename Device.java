import java.util.Scanner;

public class Device {
    private String brand;
    private String model;
    private double price;

    public Device() {
        this.brand = "";
        this.model = "";
        this.price = 0.0;
    }

    public Device(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Въведете марка: ");
        this.brand = scanner.nextLine();
        System.out.print("Въведете модел: ");
        this.model = scanner.nextLine();
        System.out.print("Въведете цена: ");
        this.price = scanner.nextDouble();
    }

    public void print() {
        System.out.println("Марка: " + brand + ", Модел: " + model + ", Цена: " + price + " лв.");
    }
}