package Expense.Tracking.App;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ExpenseTrackingAppApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(ExpenseTrackingAppApplication.class, args);
    }

    public void run(String[] args) throws Exception {
        System.out.println("http://localhost:8080");
    }
}
