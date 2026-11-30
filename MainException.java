import java.util.Scanner;

public class MainException{
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            new Chef("Мария", "maria@restaurant.com", "1234", "Junior - студена кухня");
            new Chef("Иван", "ivan@restaurant.com", "5678", "Senior - главен");
            new Waiter("Петър", "petar@restaurant.com", "1111");
            new Cleaner("Леля Йорданка", "yordanka@restaurant.com", "2222");
        } catch (InvalidEmailException e) {
            System.out.println(e.getMessage());
        }

        int choice = 0;

        while (choice != 5) {
            System.out.println("\nМЕНЮ РЕСТОРАНТ");
            System.out.println("1 Покажи всички служители");
            System.out.println("2 Виж какво работят служителите");
            System.out.println("3 Покажи само готвачите");
            System.out.println("4 Проверка на потребител (Login)");
            System.out.println("5 Изход");
            System.out.print("Избери: ");

            choice = scanner.nextInt();
            scanner.nextLine();
            System.out.println();

            if (choice == 1) {
                System.out.println("СПИСЪК СЪС СЛУЖИТЕЛИ");
                for (Employee emp : Employee.allEmployees) {
                    emp.showInfo();
                }
            } else if (choice == 2) {
                System.out.println("ЗАДЪЛЖЕНИЯ НА СЛУЖИТЕЛИТЕ");
                for (Employee emp : Employee.allEmployees) {
                    emp.work();
                }
            } else if (choice == 3) {
                System.out.println("САМО ГОТВАЧИТЕ");
                for (Employee emp : Employee.allEmployees) {
                    if (emp instanceof Chef) {
                        emp.showInfo();
                        emp.work();
                    }
                }
            } else if (choice == 4) {
                System.out.println("ПРОВЕРКА НА ПОТРЕБИТЕЛ");
                System.out.print("Въведи имейл (nickName): ");
                String email = scanner.nextLine();
                System.out.print("Въведи парола: ");
                String pass = scanner.nextLine();

                boolean found = Employee.checkCredentials(email, pass);
                System.out.println("Резултат от проверката: " + found);
            } else if (choice == 5) {
                System.out.println("Довиждане!");
            } else {
                System.out.println("Невалиден избор!");
            }
        }

        scanner.close();
    }

}
