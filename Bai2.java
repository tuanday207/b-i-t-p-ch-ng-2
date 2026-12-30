
import java.util.Scanner;

public class Bai2 {
    // Khai bao thuoc tinh
    String hoTen;
    String cccd;

    // Ham khoi tao
    public Bai2() {
        hoTen = "";
        cccd = "";
    }

    // Ham nhap thong tin
    public void nhap() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ho ten: ");
        hoTen = sc.nextLine();

        System.out.print("Nhap CCCD: ");
        cccd = sc.nextLine();
    }

    // Ham hien thi thong tin
    public void hien_thi() {
        System.out.println("Ho ten: " + hoTen);
        System.out.println("CCCD: " + cccd);
    }

    // Ham main
    public static void main(String[] args) {
        Bai2 nv = new Bai2();

        nv.nhap();

        System.out.println("\n--- THONG TIN NHAN VIEN ---");
        nv.hien_thi();
    }
}
