import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class InvalidEmailException extends Exception {
    public InvalidEmailException(String message) {
        super(message);
    }
}

interface Worker {
    void work();
}

interface validater {
    void checking(String nickName) throws InvalidEmailException;
}

abstract class Employee implements Worker, validater {
    String name;
    String nickName;
    String password;
    public static List<Employee> allEmployees = new ArrayList<>();

    public Employee(String name, String nickName, String password) throws InvalidEmailException {
        checking(nickName);
        this.name = name;
        this.nickName = nickName;
        this.password = password;
        allEmployees.add(this);
    }

    @Override
    public void checking(String nickName) throws InvalidEmailException {
        if (nickName == null || !nickName.contains("@") || !nickName.contains(".")) {
            throw new InvalidEmailException("Невалиден имейл!");
        }
    }

    public abstract void showInfo();

    public static boolean checkCredentials(String nickName, String password) {
        for (Employee emp : allEmployees) {
            if (emp.nickName.equals(nickName) && emp.password.equals(password)) {
                return true;
            }
        }
        return false;
    }
}

class Chef extends Employee {
    String type;

    public Chef(String name, String nickName, String password, String type) throws InvalidEmailException {
        super(name, nickName, password);
        this.type = type;
    }

    @Override
    public void work() {
        System.out.println(name + " прави салати и заготовки в кухнята.");
    }

    @Override
    public void showInfo() {
        System.out.println("Готвач (" + type + "): " + name + " [Имейл: " + nickName + "]");
    }
}

class Waiter extends Employee {
    public Waiter(String name, String nickName, String password) throws InvalidEmailException {
        super(name, nickName, password);
    }

    @Override
    public void work() {
        System.out.println(name + " носи храната от кухнята до масите.");
    }

    @Override
    public void showInfo() {
        System.out.println("Сервитьор: " + name + " [Имейл: " + nickName + "]");
    }
}

class Cleaner extends Employee {
    public Cleaner(String name, String nickName, String password) throws InvalidEmailException {
        super(name, nickName, password);
    }

    @Override
    public void work() {
        System.out.println(name + " чисти ресторанта.");
    }

    @Override
    public void showInfo() {
        System.out.println("Чистач: " + name + " [Имейл: " + nickName + "]");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            new Chef("Мария", "maria@restaurant.com", "1234", "Junior - студена кухня");
            new Chef("Иван", "ivan@restaurant.com", "5678", "Senior - главен");
            new Waiter("Петър", "petar@restaurant.com", "1111");
            new Cleaner("Леля Йорданка", "yordanka@restaurant.com", "2222");
            
            new Chef("Грешен", "not-an-email", "0000", "Junior");
        } catch (InvalidEmailException e) {
            System.out.println("Грешка при създаване: " + e.getMessage());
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

            try {
                if (!scanner.hasNextInt()) {
                    throw new Exception("Невалидни данни! Моля, въведете число.");
                }
                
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
                    System.out.println("Невалиден избор! Изберете между 1 и 5.");
                }

            } catch (Exception e) {
                System.out.println("Грешка: " + e.getMessage());
                scanner.nextLine();
            }
        }

        scanner.close();
    }
}