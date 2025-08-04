package firstspring;

import java.util.Scanner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

public class MainClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
        ds.setUrl("jdbc:mysql://localhost:3306/springjdbc");
        ds.setUsername("root");
        ds.setPassword("your_actual_password"); // ⚠️ Replace with your real password

        JdbcTemplate jdbcTemplate = new JdbcTemplate(ds);
        ProductService service = new ProductService(new ProductDaoImpl(jdbcTemplate));

        while (true) {
            System.out.println("************************************");
            System.out.println("1. Generate Bill by entering code and quantity");
            System.out.println("2. Exit");
            System.out.println("************************************");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    int productCode;
                    while (true) {
                        System.out.print("Enter product_code: ");
                        productCode = sc.nextInt();
                        if (!service.validateProductCode(productCode)) {
                            System.out.println("Invalid product_code, it should be >0 and 4 digit +ve number");
                        } else break;
                    }

                    int quantity;
                    while (true) {
                        System.out.print("Enter quantity: ");
                        quantity = sc.nextInt();
                        if (!service.validateQuantity(quantity)) {
                            System.out.println("Invalid quantity, it should be >0");
                        } else break;
                    }

                    try {
                        Product p = service.getProductDetails(productCode);
                        double total = service.calculatePrice(quantity, p.getProduct_price());

                        System.out.println("----------- Final Bill -----------");
                        System.out.println("Product Name       : " + p.getProduct_name());
                        System.out.println("Product Category   : " + p.getProduct_category());
                        System.out.println("Product Description: " + p.getProduct_description());
                        System.out.println("Product Price (Rs) : " + p.getProduct_price());
                        System.out.println("Quantity           : " + quantity);
                        System.out.println("Total Bill Amount  : Rs." + total);
                        System.out.println("----------------------------------");

                    } catch (Exception e) {
                        System.out.println("Error: Product not found for code " + productCode);
                    }
                    break;

                case 2:
                    System.out.println("Thanks for using TakeHome Billing!");
                    System.exit(0);

                default:
                    System.out.println("Enter option 1 to 2 only");
            }
        }
    }
}