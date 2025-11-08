import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProductManager {
    
    private static final String FILE_PATH = "products.dat";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- MENU QUẢN LÝ SẢN PHẨM ---");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Hiển thị danh sách sản phẩm");
            System.out.println("3. Tìm kiếm sản phẩm");
            System.out.println("0. Thoát");
            System.out.print("Vui lòng chọn: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                choice = -1;
            }

            switch (choice) {
                case 1:
                    addProduct(scanner);
                    break;
                case 2:
                    displayProducts();
                    break;
                case 3:
                    searchProduct(scanner);
                    break;
                case 0:
                    System.out.println("Đang thoát...");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại.");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void addProduct(Scanner scanner) {
        List<Product> products = readDataFromFile();

        try {
            System.out.print("Nhập mã sản phẩm: ");
            int id = Integer.parseInt(scanner.nextLine());
            System.out.print("Nhập tên sản phẩm: ");
            String name = scanner.nextLine();
            System.out.print("Nhập hãng sản xuất: ");
            String manufacturer = scanner.nextLine();
            System.out.print("Nhập giá: ");
            double price = Double.parseDouble(scanner.nextLine());
            System.out.print("Nhập mô tả: ");
            String description = scanner.nextLine();

            products.add(new Product(id, name, manufacturer, price, description));
            writeDataToFile(products);
            System.out.println("Đã thêm sản phẩm thành công!");

        } catch (NumberFormatException e) {
            System.err.println("Lỗi: Mã sản phẩm hoặc giá không hợp lệ.");
        }
    }

    private static void displayProducts() {
        List<Product> products = readDataFromFile();
        if (products.isEmpty()) {
            System.out.println("Không có sản phẩm nào trong danh sách.");
            return;
        }

        System.out.println("--- DANH SÁCH SẢN PHẨM ---");
        for (Product product : products) {
            System.out.println(product);
        }
    }

    private static void searchProduct(Scanner scanner) {
        List<Product> products = readDataFromFile();
        System.out.print("Nhập tên sản phẩm cần tìm: ");
        String searchName = scanner.nextLine().toLowerCase();
        
        List<Product> foundProducts = new ArrayList<>();
        for (Product product : products) {
            if (product.getName().toLowerCase().contains(searchName)) {
                foundProducts.add(product);
            }
        }

        if (foundProducts.isEmpty()) {
            System.out.println("Không tìm thấy sản phẩm nào phù hợp.");
        } else {
            System.out.println("--- KẾT QUẢ TÌM KIẾM ---");
            for (Product product : foundProducts) {
                System.out.println(product);
            }
        }
    }

    private static void writeDataToFile(List<Product> products) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(products);
        } catch (IOException e) {
            System.err.println("Lỗi khi ghi file: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static List<Product> readDataFromFile() {
        List<Product> products = new ArrayList<>();
        File file = new File(FILE_PATH);

        if (!file.exists() || file.length() == 0) {
            return products;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            products = (List<Product>) ois.readObject();
        } catch (FileNotFoundException | EOFException e) {
            
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Lỗi khi đọc file: " + e.getMessage());
        }
        
        return products;
    }
}