
import java.util.Scanner;

public class Bai7 {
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

        sc.nextLine();
    }

    // Phương thức xuất thông tin sản phẩm
    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }

    public static void main(String[] args) {
        // Tạo 2 đối tượng sản phẩm
        Bai7 sp1 = new Bai7();
        Bai7 sp2 = new Bai7();

        // Nhập sản phẩm thứ nhất
        System.out.println("=== NHAP SAN PHAM 1 ===");
        sp1.nhap();

        // Nhập sản phẩm thứ hai
        System.out.println("\n=== NHAP SAN PHAM 2 ===");
        sp2.nhap();

        // Xuất sản phẩm thứ nhất
        System.out.println("\n=== THONG TIN SAN PHAM 1 ===");
        sp1.xuat();

        // Xuất sản phẩm thứ hai
        System.out.println("\n=== THONG TIN SAN PHAM 2 ===");
        sp2.xuat();
    }
}
