package LT03_ManagementStudent;

import LT02_QuanLyNhieuDoiTuong.Book;

public class Main {
    public static void main(String[] args) {
        Student[] lst = new Student[3];
        lst[0] = new Student(1, "Nguyen Van A", 20,3.4);
        lst[1] = new Student(2, "Nguyen Van B", 22,2.4);
        lst[2] = new Student(3, "Nguyen Van C", 21,3.9);

        for (Student std : lst) {
            std.printInfo();
            System.out.print("\n");
        }

        System.out.println("Tong so sinh vien da tao: " + Student.getCount());
    }
}
