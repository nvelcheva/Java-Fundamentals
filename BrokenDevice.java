public class BrokenDevice extends Device {
    private String symptoms;
    private int repairDays;

    public BrokenDevice() {
        super();
        this.symptoms = "";
        this.repairDays = 0;
    }

    public BrokenDevice(String brand, String model, double price, String symptoms, int repairDays) {
        super(brand, model, price);
        this.symptoms = symptoms;
        this.repairDays = repairDays;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }

    public int getRepairDays() {
        return repairDays;
    }

    public void setRepairDays(int repairDays) {
        this.repairDays = repairDays;
    }

    @Override
    public void input() {
        super.input();
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Въведете симптоми на повредата: ");
        this.symptoms = scanner.nextLine();
        System.out.print("Въведете необходимо време за поправка (в дни): ");
        this.repairDays = scanner.nextInt();
    }

    @Override
    public void print() {
        super.print();
        System.out.println("Симптоми: " + symptoms + ", Дни за ремонт: " + repairDays);
    }
}