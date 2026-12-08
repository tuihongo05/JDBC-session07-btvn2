package session07_btvn2;

public class Book {
    // Thuoc tinh
    private String title; //ten sach
    private String author; //tac gia cua sach
    private double price; //gia sach

    // Ham khoi tao mac dinh
    public Book(){

    }

    // Phuong thuc getter va setter
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0){
            System.err.println("Gia khong duoc am");
        }else {
            this.price = price;
        }
    }
}