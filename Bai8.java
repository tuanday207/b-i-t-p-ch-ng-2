
public class Bai8 {
    String tenSp;
    double donGia;
    double giamGia;

    // Constructor có 3 tham số
    public Bai8(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    // Constructor có 2 tham số
    public Bai8(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    // Phương thức tính thuế nhập khẩu
    private double getThueNhapKhau() {
        return donGia * 10 / 100;
    }

    // Phương thức xuất thông tin sản phẩm
    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }

    public static void main(String[] args) {

        // Sản phẩm có giảm giá
        Bai8 sp1 = new Bai8("Laptop Dell", 15000000, 500000);

        // Sản phẩm không có giảm giá
        Bai8 sp2 = new Bai8("Chuot Logitech", 500000);

        // Xuất sản phẩm thứ nhất
        System.out.println("=== SAN PHAM 1 ===");
        sp1.xuat();

        // Xuất sản phẩm thứ hai
        System.out.println("\n=== SAN PHAM 2 ===");
        sp2.xuat();
    }
}
