
public class Bai11 {

    // Khai báo các thuộc tính private
    private String maSanPham;
    private String tenSanPham;
    private double donGia;
    private int soLuongTonKho;

    // Constructor
    public Bai11(String maSanPham, String tenSanPham,
                 double donGia, int soLuongTonKho) {

        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;

        setDonGia(donGia);
        setSoLuongTonKho(soLuongTonKho);
    }

    // Getter và Setter mã sản phẩm
    public String getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }

    // Getter và Setter tên sản phẩm
    public String getTenSanPham() {
        return tenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

    // Getter và Setter đơn giá
    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia > 0) {
            this.donGia = donGia;
        } else {
            System.out.println("Don gia phai lon hon 0!");
        }
    }

    // Getter và Setter số lượng tồn kho
    public int getSoLuongTonKho() {
        return soLuongTonKho;
    }

    public void setSoLuongTonKho(int soLuongTonKho) {
        if (soLuongTonKho >= 0) {
            this.soLuongTonKho = soLuongTonKho;
        } else {
            System.out.println("So luong ton kho khong duoc am!");
        }
    }

    // Phương thức tính tổng giá trị hàng tồn kho
    public double tinhTongGiaTriTonKho() {
        return donGia * soLuongTonKho;
    }

    // Phương thức bán hàng
    public void banHang(int soLuongBan) {

        if (soLuongBan <= 0) {
            System.out.println("So luong ban phai lon hon 0!");
        } else if (soLuongBan <= soLuongTonKho) {

            soLuongTonKho = soLuongTonKho - soLuongBan;

            System.out.println("Ban hang thanh cong!");

        } else {

            System.out.println("Khong du hang trong kho!");
        }
    }

    // Phương thức hiển thị thông tin
    public void hienThiThongTin() {
        System.out.println("Ma san pham: " + maSanPham);
        System.out.println("Ten san pham: " + tenSanPham);
        System.out.println("Don gia: " + donGia);
        System.out.println("So luong ton kho: " + soLuongTonKho);

        System.out.println("Tong gia tri ton kho: "
                + tinhTongGiaTriTonKho());
    }

    public static void main(String[] args) {

        // Tạo đối tượng sản phẩm
        Bai11 sp = new Bai11("SP001", "Laptop Dell", 15000000, 10);

        // Hiển thị thông tin ban đầu
        System.out.println("=== THONG TIN BAN DAU ===");
        sp.hienThiThongTin();

        // Thực hiện bán hàng
        System.out.println("\n=== BAN HANG ===");
        sp.banHang(3);

        // Hiển thị thông tin sau khi bán
        System.out.println("\n=== THONG TIN SAU KHI BAN ===");
        sp.hienThiThongTin();
    }
}
