import java.util.Scanner;


class WrongUserException extends Exception {
    public WrongUserException(String message) {
        super(message);
    }
}

class WrongPhoneNumberException extends Exception {
    public WrongPhoneNumberException(String message) {
        super(message);
    }
}

interface ValidatePhone {
    boolean validatePhoneNumber(String phoneNumber) throws WrongPhoneNumberException;
}

class User implements ValidatePhone {
    private String username;
    private String password;
    private String phoneNumber;

    public User(String username, String password, String phoneNumber) {
        this.username = username;
        this.password = password;
        this.phoneNumber = phoneNumber;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public boolean validatePhoneNumber(String phoneNumber) throws WrongPhoneNumberException {
        if (phoneNumber == null || phoneNumber.isEmpty()) {
            throw new WrongPhoneNumberException("Телефонният номер е празен!");
        }
        
        for (int i = 0; i < phoneNumber.length(); i++) {
            char c = phoneNumber.charAt(i);
            if (c < '0' || c > '9') {
                throw new WrongPhoneNumberException("Номерът трябва да съдържа само цифри!");
            }
        }
        return true;
    }
}

class UsernameValidator {
    public void validate(String username) throws WrongUserException {
        if (username == null) {
            throw new WrongUserException("Името не може да е празно.");
        }
        
        int length = username.length();
        if (length < 3 || length > 15) {
            throw new WrongUserException("Дължината трябва да е между 3 и 15 символа.");
        }
        
        for (int i = 0; i < length; i++) {
            char c = username.charAt(i);
            boolean isLower = (c >= 'a' && c <= 'z'); 
            boolean isDigit = (c >= '0' && c <= '9'); 
            boolean isSpecial = (c == '_' || c == '-'); 
            
            if (!isLower && !isDigit && !isSpecial) {
                throw new WrongUserException("Името съдържа забранени символи! Само а-з, 0-9, _ и -");
            }
        }
    }
}


class PasswordValidator {
    public boolean validate(String password) {
        if (password == null) return false;
        
        
        if (password.length() < 11) {
            return false;
        }
        
    
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            boolean isLower = (c >= 'a' && c <= 'z');
            boolean isUpper = (c >= 'A' && c <= 'Z');
            
            if (!isLower && !isUpper) {
                return false; 
            }
        }
        return true;
    }
}

public class UserSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
        User[] users = new User[10];
        int userCount = 0;

        UsernameValidator userValidator = new UsernameValidator();
        PasswordValidator passValidator = new PasswordValidator();

        while (true) {
            System.out.println("\nМЕНЮ");
            System.out.println("1 Регистрация");
            System.out.println("2 Вход");
            System.out.println("3 Изход");
            System.out.print("Избери опция: ");
            
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                System.out.println("\nРЕГИСТРАЦИЯ");
                
                
                System.out.print("Въведи потребителско име: ");
                String username = scanner.nextLine();

                
                boolean alreadyExists = false;
                for (int i = 0; i < userCount; i++) {
                    if (users[i].getUsername().equals(username)) {
                        alreadyExists = true;
                        break;
                    }
                }

                if (alreadyExists) {
                    System.out.println("ГРЕШКА: Това потребителско име вече е заето!");
                    continue; 
                }

                
                try {
                    userValidator.validate(username);
                } catch (WrongUserException e) {
                    System.out.println("ГРЕШКА в името: " + e.getMessage());
                    continue;
                }

                
                System.out.print("Въведи парола (мин. 11 букви, само латиница): ");
                String pass1 = scanner.nextLine();

                System.out.print("Повтори паролата: ");
                String pass2 = scanner.nextLine();

                if (!pass1.equals(pass2)) {
                    System.out.println("ГРЕШКА: Двете пароли не съвпадат!");
                    continue;
                }

                if (!passValidator.validate(pass1)) {
                    System.out.println("ГРЕШКА: Паролата трябва да е поне 11 символа и да съдържа само букви (без цифри и специални знаци)!");
                    continue;
                }

                System.out.print("Въведи телефонен номер (само цифри): ");
                String phone = scanner.nextLine();

                User tempUser = new User("", "", "");
                try {
                    tempUser.validatePhoneNumber(phone);
                } catch (WrongPhoneNumberException e) {
                    System.out.println("ГРЕШКА с телефона: " + e.getMessage());
                    continue;
                }

                if (userCount < users.length) {
                    users[userCount] = new User(username, pass1, phone);
                    userCount++;
                    System.out.println("УСПЕХ! Успешно се регистрира!");
                } else {
                    System.out.println("Масивът е пълен, няма място за нови потребители.");
                }

            } else if (choice.equals("2")) {
                System.out.println("\nВХОД");
                System.out.print("Потребителско име: ");
                String inputUser = scanner.nextLine();

                System.out.print("Парола: ");
                String inputPass = scanner.nextLine();

                boolean loginSuccess = false;
                for (int i = 0; i < userCount; i++) {
                    if (users[i].getUsername().equals(inputUser) && users[i].getPassword().equals(inputPass)) {
                        loginSuccess = true;
                        break;
                    }
                }

                if (loginSuccess) {
                    System.out.println("УСПЕШЕН ВХОД! Добре дошъл, " + inputUser + "!");
                } else {
                    System.out.println("ГРЕШКА: Грешно потребителско име или парола!");
                }

            } else if (choice.equals("3")) {
                System.out.println("Чао! До скоро!");
                break;
            } else {
                System.out.println("Невалиден избор, опитай пак.");
            }
        }
        
        scanner.close();
    }
}