    

import java.io.FileWriter;
import java.io.IOException;


interface Logger {
    void log(String message);
}


class ConsoleLogger implements Logger {
    @Override
    public void log(String message) {
        System.out.println(message);
    }
}

class FileLogger implements Logger {
    private static final String FILE_NAME = "application.log";

    @Override
    public void log(String message) {
        try (FileWriter fileWriter = new FileWriter(FILE_NAME, true)) {
            fileWriter.write(message + "\n");
        } catch (IOException e) {
            System.err.println("Error writing to log file: " + e.getMessage());
        }
    }
}


class OrderService {
    private final Logger logger;

    public OrderService(Logger logger) {
        this.logger = logger;
    }

    public void createOrder(String productName) {
    
        logger.log("Order created: " + productName);
    }
}


public class DependencyInjection {
    public static void main(String[] args) {
    
        OrderService service1 = new OrderService(new ConsoleLogger());
        service1.createOrder("Laptop");

        
        OrderService service2 = new OrderService(new FileLogger());
        service2.createOrder("Keyboard");
        
        System.out.println("Check application.log for the file log message.");
    }
}

    

