package LT02_QuanLyNhieuDoiTuong;

public class Main {
    public static void main(String[] args) {
        Book[] lst_book = new Book[3];
        lst_book[0] = new Book("sach so mot", "tac gia 1", 220000);
        lst_book[1] = new Book("sach so hai", "tac gia 2", 450000);
        lst_book[2] = new Book("sach so ba", "tac gia 3", 790000);

        for (Book book : lst_book) {
            book.printInfo();
            System.out.print("\n");
        }

    }
}
