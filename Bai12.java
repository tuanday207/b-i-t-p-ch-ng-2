
public class Bai12 {

    // Khai báo thuộc tính private
    private double chieuDai;
    private double chieuRong;

    // Constructor mặc định
    public Bai12() {
        chieuDai = 1.0;
        chieuRong = 1.0;
    }

    // Constructor có tham số
    public Bai12(double chieuDai, double chieuRong) {
        setChieuDai(chieuDai);
        setChieuRong(chieuRong);
    }

    // Getter lấy chiều dài
    public double getChieuDai() {
        return chieuDai;
    }

    // Setter thay đổi chiều dài
    public void setChieuDai(double chieuDai) {
        if (chieuDai > 0) {
            this.chieuDai = chieuDai;
        } else {
            System.out.println("Chieu dai phai lon hon 0!");
        }
    }

    // Getter lấy chiều rộng
    public double getChieuRong() {
        return chieuRong;
    }

    // Setter thay đổi chiều rộng
    public void setChieuRong(double chieuRong) {
        if (chieuRong > 0) {
            this.chieuRong = chieuRong;
        } else {
            System.out.println("Chieu rong phai lon hon 0!");
        }
    }

    // Phương thức tính chu vi
    public double tinhChuVi() {
        return (chieuDai + chieuRong) * 2;
    }

    // Phương thức tính diện tích
    public double tinhDienTich() {
        return chieuDai * chieuRong;
    }

    // Phương thức kiểm tra hình vuông
    public boolean kiemTraHinhVuong() {
        return chieuDai == chieuRong;
    }

    // Phương thức hiển thị thông tin
    public void hienThiThongTin() {
        System.out.println("Chieu dai: " + chieuDai);
        System.out.println("Chieu rong: " + chieuRong);
        System.out.println("Chu vi: " + tinhChuVi());
        System.out.println("Dien tich: " + tinhDienTich());

        if (kiemTraHinhVuong()) {
            System.out.println("Day la hinh vuong");
        } else {
            System.out.println("Day la hinh chu nhat");
        }
    }

    public static void main(String[] args) {

        // Tạo đối tượng hình chữ nhật
        Bai12 hcn = new Bai12(10, 5);

        // Hiển thị thông tin
        System.out.println("=== THONG TIN HINH CHU NHAT ===");
        hcn.hienThiThongTin();

        // Thay đổi kích thước
        hcn.setChieuDai(8);
        hcn.setChieuRong(8);

        // Kiểm tra lại
        System.out.println("\n=== SAU KHI THAY DOI ===");
        hcn.hienThiThongTin();
    }
}
