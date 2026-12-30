
import java.util.Scanner;

public class Bai5 {
    int Dai, Rong;

    // Constructor mặc định
    public Bai5() {
        Dai = 0;
        Rong = 0;
    }

    // Constructor có tham số
    public Bai5(int dai, int rong) {
        Dai = dai;
        Rong = rong;
    }

    // Phương thức nhập chiều dài và chiều rộng
    public void nhap_hcn() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chieu dai: ");
        Dai = sc.nextInt();

        System.out.print("Nhap chieu rong: ");
        Rong = sc.nextInt();
    }

    // Phương thức tính diện tích
    public int dien_tich() {
        return Dai * Rong;
    }

    // Phương thức kiểm tra hình vuông
    public void isSquare() {
        if (Dai == Rong) {
            System.out.println("Ban Vua Nhap Hinh Vuong");
        } else {
            System.out.println("Ban Vua Nhap Hinh Chu Nhat");
        }
    }

    public static void main(String[] args) {
        // Tạo đối tượng hình chữ nhật
        Bai5 hcn = new Bai5();

        // Nhập thông tin
        hcn.nhap_hcn();

        // Xuất diện tích
        System.out.println("Dien tich: " + hcn.dien_tich());

        // Kiểm tra hình
        hcn.isSquare();
    }
}
