
public class Bai9 {

    // Khai báo thuộc tính private
    private String tenSp;
    private double donGia;
    private double giamGia;

    // Constructor có 3 tham số
    public Bai9(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    // Constructor có 2 tham số
    public Bai9(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    // Getter lấy tên sản phẩm
    public String getTenSp() {
        return tenSp;
    }

    // Setter thay đổi tên sản phẩm
    public void setTenSp(String tenSp) {
        this.tenSp = tenSp;
    }

    // Getter lấy đơn giá
    public double getDonGia() {
        return donGia;
    }

    // Setter thay đổi đơn giá
    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    // Getter lấy giảm giá
    public double getGiamGia() {
        return giamGia;
    }

    // Setter thay đổi giảm giá
    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }

    // Phương thức tính thuế nhập khẩu
    private double getThueNhapKhau() {
        return donGia * 10 / 100;
    }

    // Phương thức xuất thông tin
    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }

    public static void main(String[] args) {

        // Tạo đối tượng sản phẩm
        Bai9 sp = new Bai9("Laptop Dell", 15000000, 500000);

        // Lấy thông tin bằng Getter
        System.out.println("Ten san pham: " + sp.getTenSp());
        System.out.println("Don gia: " + sp.getDonGia());
        System.out.println("Giam gia: " + sp.getGiamGia());

        // Thay đổi thông tin bằng Setter
        sp.setTenSp("Laptop Asus");
        sp.setDonGia(18000000);
        sp.setGiamGia(1000000);

        // Xuất thông tin sau khi thay đổi
        System.out.println("\n=== THONG TIN SAU KHI THAY DOI ===");
        sp.xuat();
    }
}
