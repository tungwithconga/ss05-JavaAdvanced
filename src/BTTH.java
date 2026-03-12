import java.util.*;
public class BTTH {
    static class Product {
        private int id;
        private String name;
        private double price;
        private int quantity;
        private String category;

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }


        public Product(int id, String name, double price, int quantity, String category) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.quantity = quantity;
            this.category = category;
        }
        @Override
        public String toString(){
            return String.format("%-5d %-15s %-10.2f %-10d %-15s",id,name,price,quantity,category);
        }

    }
    static class InvalidProductException extends Exception {
        public InvalidProductException(String message) {
            super(message);
        }
    }

    static class ProductManager {
        private List<Product> products = new ArrayList<>();

        public void addProduct(Product product) throws InvalidProductException {
            if (products.stream().anyMatch(p -> p.getId() == product.getId())) {
                throw new InvalidProductException("ID sản phẩm đã tồn tại!");
            }
            products.add(product);
        }

        public void displayProducts() {
            System.out.printf("%-5s %-15s %-10s %-10s %-15s\n",
                    "ID", "Name", "Price", "Quantity", "Category");
            products.forEach(System.out::println);
        }

        public void updateQuantity(int id, int newQuantity) throws InvalidProductException {
            Product product = products.stream()
                    .filter(p -> p.getId() == id)
                    .findFirst()
                    .orElseThrow(() -> new InvalidProductException("Không tìm thấy sản phẩm với ID: " + id));
            product.setQuantity(newQuantity);
        }

        public void deleteOutOfStock() {
            products.removeIf(p -> p.getQuantity() == 0);
        }
    }

    public static class Start {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            ProductManager manager = new ProductManager();

            while (true) {
                System.out.println("========= PRODUCT MANAGEMENT SYSTEM =========");
                System.out.println("1. Thêm sản phẩm mới");
                System.out.println("2. Hiển thị danh sách sản phẩm");
                System.out.println("3. Cập nhật số lượng theo ID");
                System.out.println("4. Xóa sản phẩm đã hết hàng");
                System.out.println("5. Thoát chương trình");
                System.out.println("=============================================");
                System.out.print("Chọn chức năng: ");

                int choice = sc.nextInt();
                sc.nextLine();

                try {
                    switch (choice) {
                        case 1:
                            System.out.print("Nhập ID: ");
                            int id = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Nhập tên: ");
                            String name = sc.nextLine();
                            System.out.print("Nhập giá: ");
                            double price = sc.nextDouble();
                            System.out.print("Nhập số lượng: ");
                            int quantity = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Nhập danh mục: ");
                            String category = sc.nextLine();

                            manager.addProduct(new Product(id, name, price, quantity, category));
                            System.out.println("Thêm sản phẩm thành công!");
                            break;

                        case 2:
                            manager.displayProducts();
                            break;

                        case 3:
                            System.out.print("Nhập ID sản phẩm cần cập nhật: ");
                            int updateId = sc.nextInt();
                            System.out.print("Nhập số lượng mới: ");
                            int newQuantity = sc.nextInt();
                            manager.updateQuantity(updateId, newQuantity);
                            System.out.println("Cập nhật thành công!");
                            break;

                        case 4:
                            manager.deleteOutOfStock();
                            System.out.println("Đã xóa các sản phẩm hết hàng!");
                            break;

                        case 5:
                            System.out.println("Thoát chương trình.");
                            return;

                        default:
                            System.out.println("Lựa chọn không hợp lệ!");
                    }
                } catch (InvalidProductException e) {
                    System.out.println("Lỗi: " + e.getMessage());
                }
            }
        }
    }

}
