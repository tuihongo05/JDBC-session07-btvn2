package session07_btvn2;

public class session07_btvn2 {
    public static void main(String[] args) {
        // Khoi tao doi tuong Book
        Book myBook = new Book();

        // Thiet lap thuoc tinh
        myBook.setTitle("Java Programming");
        myBook.setAuthor("John Doe");

        // Thiet lap gia tri hop le
        myBook.setPrice(29.99);

        // Hien thi thong tin sach
        System.out.println("Tieu de: "+ myBook.getTitle());
        System.out.println("Tac gia: "+ myBook.getAuthor());
        System.out.printf("Gia: "+ myBook.getPrice());

        // Thu thay doi gia thanh cong
        myBook.setPrice(35.50);
        System.out.println("\nGia moi: "+ myBook.getPrice());

        // Thu thay doi gia khong hop le
        myBook.setPrice(-5.00);
    }
}
