
import java.util.Scanner;

public class Bai3 {
    // Khai bao 2 thuoc tinh
    int x, y;

    // Ham khoi tao co 2 tham so
    public Bai3(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Phuong thuc tinh tong 2 so
    public int tinhTong() {
        return x + y;
    }

    // Ham main
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhap gia tri x va y
        System.out.print("Nhap x: ");
        int x = sc.nextInt();

        System.out.print("Nhap y: ");
        int y = sc.nextInt();

        // Tao doi tuong Bai3
        Bai3 pt = new Bai3(x, y);

        // Tinh va hien thi tong
        System.out.println("Tong hai so la: " + pt.tinhTong());

        sc.close();
    }
}
