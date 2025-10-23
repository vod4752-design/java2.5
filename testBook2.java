public class testBook2 {public static void main(String[] args) {
    // Tạo mảng các tác giả
    Author[] authors = new Author[2];
    authors[0] = new Author("Tan Ah Teck", "ahteck@ntu.edu.sg", 'm');
    authors[1] = new Author("Paul Tan", "paul@somewhere.com", 'm');

    // Tạo một quyển sách có 2 tác giả
    Book2 javaDummy = new Book2("Java for Dummy", authors, 19.95, 99);

    // In thông tin sách (gọi toString)
    System.out.println(javaDummy);

    // Kiểm tra các getter
    System.out.println("Book name: " + javaDummy.getName());
    System.out.println("Price: " + javaDummy.getPrice());
    System.out.println("Quantity: " + javaDummy.getQty());

    // In danh sách tên các tác giả
    System.out.println("Authors: " + javaDummy.getAuthorsname());

    // Thay đổi giá và số lượng
    javaDummy.setprice(29.95);
    javaDummy.setQty(50);

    // In lại sau khi cập nhật
    System.out.println("\nAfter updating price and qty:");
    System.out.println(javaDummy);
}
}
