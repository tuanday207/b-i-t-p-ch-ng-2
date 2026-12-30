
public class Bai13 {

    // Khai báo các thuộc tính private
    private String maNhanVien;
    private String hoTen;
    private double luongCoBan;
    private int soNgayCong;

    // Constructor mặc định
    public Bai13() {
        maNhanVien = "";
        hoTen = "";
        luongCoBan = 1;
        soNgayCong = 0;
    }

    // Constructor có đầy đủ tham số
    public Bai13(String maNhanVien, String hoTen,
                 double luongCoBan, int soNgayCong) {

        this.maNhanVien = maNhanVien;
        this.hoTen = hoTen;

        setLuongCoBan(luongCoBan);
        setSoNgayCong(soNgayCong);
    }

    // Getter và Setter mã nhân viên
    public String getMaNhanVien() {
        return maNhanVien;
    }

    public void setMaNhanVien(String maNhanVien) {
        this.maNhanVien = maNhanVien;
    }

    // Getter và Setter họ tên
    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    // Getter và Setter lương cơ bản
    public double getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(double luongCoBan) {
        if (luongCoBan > 0) {
            this.luongCoBan = luongCoBan;
        } else {
            System.out.println("Luong co ban phai lon hon 0!");
        }
    }

    // Getter và Setter số ngày công
    public int getSoNgayCong() {
        return soNgayCong;
    }

    public void setSoNgayCong(int soNgayCong) {
        if (soNgayCong >= 0 && soNgayCong <= 31) {
            this.soNgayCong = soNgayCong;
        } else {
            System.out.println("So ngay cong phai tu 0 den 31!");
        }
    }

    // Phương thức tính lương thực lĩnh
    public double tinhLuongThucLinh() {
        return luongCoBan * soNgayCong / 26;
    }

    // Phương thức hiển thị thông tin
    public void hienthi() {
        System.out.println("Ma nhan vien: " + maNhanVien);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Luong co ban: " + luongCoBan);
        System.out.println("So ngay cong: " + soNgayCong);
        System.out.println("Luong thuc linh: " + tinhLuongThucLinh());
    }

    public static void main(String[] args) {

        // Tạo đối tượng nhân viên
        Bai13 nv = new Bai13(
            "NV001",
            "Nguyen Van An",
            10000000,
            26
        );

        // Hiển thị thông tin nhân viên
        System.out.println("=== THONG TIN NHAN VIEN ===");
        nv.hienthi();
    }
}
