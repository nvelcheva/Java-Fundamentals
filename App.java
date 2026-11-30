import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

interface GetProductsTo {
    double getPrice();
    String getType();
}

interface DeliveryAPI {
    int getNumber(int idOfProvider);
    String getType(int idOfProvider);
    int getIdOfProvider();
}


class StoreException extends Exception {
    public StoreException(String message) {
        super(message);
    }
}


abstract class BaseProduct implements GetProductsTo, DeliveryAPI {
    protected String type;
    protected double price;
    protected int idOfProvider;
    protected int number;

    public BaseProduct(String type, double price, int idOfProvider, int number) {
        this.type = type;
        this.price = price;
        this.idOfProvider = idOfProvider;
        this.number = number;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String getType() {
        return type;
    }

    @Override
    public int getNumber(int idOfProvider) {
        return this.idOfProvider == idOfProvider ? number : 0;
    }

    @Override
    public String getType(int idOfProvider) {
        return this.idOfProvider == idOfProvider ? type : null;
    }

    @Override
    public int getIdOfProvider() {
        return idOfProvider;
    }
}

class Product1 extends BaseProduct {
    public Product1(String type, double price, int idOfProvider, int number) {
        super(type, price, idOfProvider, number);
    }
}

class Product2 extends BaseProduct {
    public Product2(String type, double price, int idOfProvider, int number) {
        super(type, price, idOfProvider, number);
    }
}

class Product3 extends BaseProduct {
    public Product3(String type, double price, int idOfProvider, int number) {
        super(type, price, idOfProvider, number);
    }
}

class PresentStore {
    ArrayList<GetProductsTo> products = new ArrayList<>();
    ArrayList<DeliveryAPI> devApi = new ArrayList<>();

    public void addProduct(BaseProduct p) throws StoreException {
        if (p == null || p.price <= 0 || p.number < 0 || p.idOfProvider <= 0) {
            throw new StoreException("Невалидни данни за продукт!");
        }
        products.add(p);
        devApi.add(p);
    }

    public List<String> getProductsUnderPrice(double maxPrice) throws StoreException {
        if (maxPrice <= 0) {
            throw new StoreException("Максималната цена трябва да е положително число!");
        }
        List<String> result = new ArrayList<>();
        for (GetProductsTo p : products) {
            if (p.getPrice() < maxPrice) {
                result.add(p.getType() + " - " + p.getPrice());
            }
        }
        if (result.isEmpty()) {
            throw new StoreException("Няма продукти под цена " + maxPrice);
        }
        return result;
    }

    public List<String> getProviderStock(int providerId) throws StoreException {
        if (providerId <= 0) {
            throw new StoreException("Невалидно ID на доставчик!");
        }
        List<String> result = new ArrayList<>();
        for (DeliveryAPI api : devApi) {
            if (api.getIdOfProvider() == providerId) {
                result.add(api.getType(providerId) + " -> наличност: " + api.getNumber(providerId));
            }
        }
        if (result.isEmpty()) {
            throw new StoreException("Няма намерени продукти за доставчик с ID " + providerId);
        }
        return result;
    }

    public void saveListsToFile(String fileName, List<String> cheapProducts, List<String> providerStock) throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(fileName))) {
            out.println("=== Подаръци под зададената цена ===");
            for (String item : cheapProducts) {
                out.println(item);
            }

            out.println("\n=== Наличности на доставчика ===");
            for (String stock : providerStock) {
                out.println(stock);
            }
        }
    }
}

public class App {
    public static void main(String[] args) {
        PresentStore store = new PresentStore();

        try {
            store.addProduct(new Product1("Чаша", 14.90, 101, 25));
            store.addProduct(new Product2("Парфюм", 65.00, 102, 10));
            store.addProduct(new Product3("Кутия шоколад", 9.50, 101, 40));

            List<String> underPrice = store.getProductsUnderPrice(20.0);
            List<String> providerStock = store.getProviderStock(101);

            System.out.println("Подаръци под 20.00: " + underPrice);
            System.out.println("Наличности за доставчик 101: " + providerStock);

            
            store.saveListsToFile("output.txt", underPrice, providerStock);
            System.out.println("Списъците са записани успешно в output.txt");

        } catch (StoreException e) {
            System.out.println("Грешка в магазина: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Грешка при запис във файл: " + e.getMessage());
        }
    }
}