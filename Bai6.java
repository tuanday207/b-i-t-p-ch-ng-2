
import java.util.Scanner;

public class Bai6 {
    String tenSp;
    double donGia;
    double giamGia;

    // Phương thức tính thuế nhập khẩu
    public double getThueNhapKhau() {
        return donGia * 10 / 100;
    }

    // Phương thức nhập thông tin sản phẩm
    public void nhap() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ten san pham: ");
        tenSp = sc.nextLine();

        System.out.print("Nhap don gia: ");
        donGia = sc.nextDouble();

        System.out.print("Nhap giam gia: ");
        giamGia = sc.nextDouble();
    }

    // Phương thức xuất thông tin sản phẩm
    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }

    public static void main(String[] args) {
        // Tạo đối tượng sản phẩm
        Bai6 sp = new Bai6();

        // Nhập thông tin
        sp.nhap();

        // Xuất thông tin
        System.out.println("\n--- THONG TIN SAN PHAM ---");
        sp.xuat();
    }
}
