import java.io.*;

class WrongPhoneNumberException extends Exception {
    public WrongPhoneNumberException(String message) {
        super(message);
    }
}

class NoMoreProductsException extends Exception {
    public NoMoreProductsException(String message) {
        super(message);
    }
}

interface ValidatePhone {
    static boolean validatePhoneNumber(String phoneNumber) throws WrongPhoneNumberException {
        if (phoneNumber == null || !phoneNumber.matches("\\d+") || phoneNumber.length() < 10) {
            throw new WrongPhoneNumberException("Invalid phone number");
        }
        return true;
    }
}

class Provider implements Serializable {
    private String name;
    private String phoneNumber;

    public Provider(String name, String phoneNumber) throws WrongPhoneNumberException {
        ValidatePhone.validatePhoneNumber(phoneNumber);
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
}

abstract class Product implements Serializable {
    protected int inventoryNumber;
    protected double price;
    protected int quantity;
    protected Provider provider;

    public Product(int inventoryNumber, double price, int quantity, Provider provider) {
        this.inventoryNumber = inventoryNumber;
        this.price = price;
        this.quantity = quantity;
        this.provider = provider;
    }

    public abstract double getPromotionalPrice();

    public boolean sellProduct(int piece) throws NoMoreProductsException {
        if (piece > quantity) {
            throw new NoMoreProductsException("Not enough products");
        }
        quantity -= piece;
        return true;
    }

    public int getQuantity() { return quantity; }
}

class Electronics extends Product {
    private String manufacturer;
    private String model;

    public Electronics(int inventoryNumber, double price, int quantity, Provider provider, String manufacturer, String model) {
        super(inventoryNumber, price, quantity, provider);
        this.manufacturer = manufacturer;
        this.model = model;
    }

    @Override
    public double getPromotionalPrice() {
        return price * 0.9;
    }
}

class Book extends Product {
    private String author;
    private String title;

    public Book(int inventoryNumber, double price, int quantity, Provider provider, String author, String title) {
        super(inventoryNumber, price, quantity, provider);
        this.author = author;
        this.title = title;
    }

    @Override
    public double getPromotionalPrice() {
        return price * 0.5;
    }
}

interface ImportData {
    Object[] importDataFromFile() throws IOException, ClassNotFoundException;
}

class ProductLoader implements ImportData {
    @Override
    public Object[] importDataFromFile() throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("salesproducts.ser"))) {
            return (Object[]) ois.readObject();
        }
    }
}

class BlackFriday {
    public static Electronics[] electronics;
    public static Book[] books;

    public static void processSales() {
        try {
            ProductLoader loader = new ProductLoader();
            Object[] data = loader.importDataFromFile();
            
            int eCount = 0;
            int bCount = 0;
            for (Object obj : data) {
                if (obj instanceof Electronics) eCount++;
                else if (obj instanceof Book) bCount++;
            }
            
            electronics = new Electronics[eCount];
            books = new Book[bCount];
            
            int eIdx = 0;
            int bIdx = 0;
            for (Object obj : data) {
                if (obj instanceof Electronics) {
                    electronics[eIdx++] = (Electronics) obj;
                } else if (obj instanceof Book) {
                    books[bIdx++] = (Book) obj;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

public class StoreApp {
    public static void generateSampleFile() {
        try {
            Provider p1 = new Provider("K&K Electronics LTD", "0878457123");
            Provider p2 = new Provider("Ciela LTD", "0878453453");
            Product[] products = {
                new Electronics(868978787, 1500.0, 200, p1, "LG", "86UH955V"),
                new Book(673568573, 25.99, 1000, p2, "Terry Pratchett", "Small Gods")
            };
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("salesproducts.ser"))) {
                oos.writeObject(products);
                System.out.println("Файлът salesproducts.ser беше успешно създаден и обектите са записани в него.\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        generateSampleFile();
        BlackFriday.processSales();
        System.out.println("Заредени електроники: " + BlackFriday.electronics.length);
        System.out.println("Заредени книги: " + BlackFriday.books.length);
    }
}