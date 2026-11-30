import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Service {
    private List<Device> healthyDevices;
    private List<BrokenDevice> brokenDevices;

    public Service() {
        this.healthyDevices = new ArrayList<>();
        this.brokenDevices = new ArrayList<>();
    }

    public void inputServiceData() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Колко здрави устройства искате да въведете? ");
        int n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.println("Здраво устройство #" + (i + 1));
            Device d = new Device();
            d.input();
            healthyDevices.add(d);
        }

        System.out.print("Колко повредени устройства искате да въведете? ");
        int m = scanner.nextInt();
        for (int i = 0; i < m; i++) {
            System.out.println("Повредено устройство #" + (i + 1));
            BrokenDevice bd = new BrokenDevice();
            bd.input();
            brokenDevices.add(bd);
        }
    }

    public void printServiceData() {
        System.out.println("\nЗДРАВИ УСТРОЙСТВА");
        for (Device d : healthyDevices) {
            d.print();
        }

        System.out.println("\nПОВРЕДЕНИ УСТРОЙСТВА");
        for (BrokenDevice bd : brokenDevices) {
            bd.print();
        }
    }

    public void addNewDevice(Device device) {
        healthyDevices.add(device);
        System.out.println("Добавено ново устройство успешно!");
    }

    public void acceptBrokenDevice(BrokenDevice brokenDevice) {
        brokenDevices.add(brokenDevice);
        System.out.println("Заявката за повредено устройство е приета!");
    }

    public void repairDevice(int indexInBrokenList) {
        if (indexInBrokenList >= 0 && indexInBrokenList < brokenDevices.size()) {
            BrokenDevice repaired = brokenDevices.remove(indexInBrokenList);
            Device healthy = new Device(repaired.getBrand(), repaired.getModel(), repaired.getPrice());
            healthyDevices.add(healthy);
            System.out.println("Устройството беше поправено и преместено при здравите!");
        } else {
            System.out.println("Невалиден индекс на повредено устройство.");
        }
    }

    public void printDevicesBySymptom(String targetSymptom) {
        System.out.println("Устройства със симптом: " + targetSymptom);
        boolean found = false;
        for (BrokenDevice bd : brokenDevices) {
            if (bd.getSymptoms().toLowerCase().contains(targetSymptom.toLowerCase())) {
                bd.print();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Няма намерени устройства с този симптом.");
        }
    }

    public double calculateTotalDevicesPrice() {
        double total = 0;
        for (Device d : healthyDevices) {
            total += d.getPrice();
        }
        for (BrokenDevice bd : brokenDevices) {
            total += bd.getPrice();
        }
        return total;
    }

    public double calculateRepairRevenue(double pricePerDay) {
        double totalRevenue = 0;
        for (BrokenDevice bd : brokenDevices) {
            totalRevenue += bd.getRepairDays() * pricePerDay;
        }
        return totalRevenue;
    }



    public void saveToFile(String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println(healthyDevices.size());
            for (Device d : healthyDevices) {
                writer.println(d.getBrand());
                writer.println(d.getModel());
                writer.println(d.getPrice());
            }

            writer.println(brokenDevices.size());
            for (BrokenDevice bd : brokenDevices) {
                writer.println(bd.getBrand());
                writer.println(bd.getModel());
                writer.println(bd.getPrice());
                writer.println(bd.getSymptoms());
                writer.println(bd.getRepairDays());
            }
            System.out.println("Данните бяха успешно записани във файл: " + filename);
        } catch (IOException e) {
            System.out.println("Възникна грешка при запис във файл: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            healthyDevices.clear();
            brokenDevices.clear();

            String line = reader.readLine();
            if (line != null) {
                int healthyCount = Integer.parseInt(line.trim());
                for (int i = 0; i < healthyCount; i++) {
                    String brand = reader.readLine();
                    String model = reader.readLine();
                    double price = Double.parseDouble(reader.readLine().trim());
                    healthyDevices.add(new Device(brand, model, price));
                }
            }
            line = reader.readLine();
            if (line != null) {
                int brokenCount = Integer.parseInt(line.trim());
                for (int i = 0; i < brokenCount; i++) {
                    String brand = reader.readLine();
                    String model = reader.readLine();
                    double price = Double.parseDouble(reader.readLine().trim());
                    String symptoms = reader.readLine();
                    int repairDays = Integer.parseInt(reader.readLine().trim());
                    brokenDevices.add(new BrokenDevice(brand, model, price, symptoms, repairDays));
                }
            }
            System.out.println("Данните бяха успешно заредени от файл: " + filename);
        } catch (IOException e) {
            System.out.println("Възникна грешка при четене от файл: " + e.getMessage());
        }
    }
}