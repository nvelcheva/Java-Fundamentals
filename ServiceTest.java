public class ServiceTest {
    public static void main(String[] args) {
        Service myService = new Service();

        Device d1 = new Device("Apple", "iPhone 13", 1200.0);
        myService.addNewDevice(d1);

        BrokenDevice bd1 = new BrokenDevice("Lenovo", "ThinkPad", 900.0, "Счупена клавиатура и софтуерен проблем", 4);
        myService.acceptBrokenDevice(bd1);

        System.out.println("\nСЪСТОЯНИЕ НА СЕРВИЗА");
        myService.printServiceData();

        double totalDevicesPrice = myService.calculateTotalDevicesPrice();
        System.out.println("\nОбща цена на всички устройства в сервиза: " + totalDevicesPrice + " лв.");

        double pricePerDay = 40.0;
        double repairRevenue = myService.calculateRepairRevenue(pricePerDay);
        System.out.println("Очаквани приходи от ремонти: " + repairRevenue + " лв.");

        System.out.println("\nРЕМОНТ НА УСТРОЙСТВО");
        myService.repairDevice(0);

        myService.printServiceData();
    }
}