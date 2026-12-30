
import java.util.Scanner;

public class Bai10 {

    // Khai báo các thuộc tính private
    private String maSinhVien;
    private String hoTen;
    private int tuoi;
    private float diemTrungBinh;

    // Constructor không tham số
    public Bai10() {
        maSinhVien = "";
        hoTen = "";
        tuoi = 18;
        diemTrungBinh = 0;
    }

    // Constructor có đầy đủ tham số
    public Bai10(String maSinhVien, String hoTen,
                 int tuoi, float diemTrungBinh) {
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        setTuoi(tuoi);
        setDiemTrungBinh(diemTrungBinh);
    }

    // Getter và Setter mã sinh viên
    public String getMaSinhVien() {
        return maSinhVien;
    }

    public void setMaSinhVien(String maSinhVien) {
        this.maSinhVien = maSinhVien;
    }

    // Getter và Setter họ tên
    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    // Getter và Setter tuổi
    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        if (tuoi >= 18 && tuoi <= 100) {
            this.tuoi = tuoi;
        } else {
            System.out.println("Tuoi phai tu 18 den 100!");
        }
    }

    // Getter và Setter điểm trung bình
    public float getDiemTrungBinh() {
        return diemTrungBinh;
    }

    public void setDiemTrungBinh(float diemTrungBinh) {
        if (diemTrungBinh >= 0 && diemTrungBinh <= 10) {
            this.diemTrungBinh = diemTrungBinh;
        } else {
            System.out.println("Diem phai tu 0 den 10!");
        }
    }

    // Phương thức xếp loại học lực
    public String xepLoaiHocLuc() {
        if (diemTrungBinh >= 8) {
            return "Gioi";
        } else if (diemTrungBinh >= 6.5) {
            return "Kha";
        } else if (diemTrungBinh >= 5) {
            return "Trung binh";
        } else {
            return "Yeu";
        }
    }

    // Phương thức hiển thị thông tin
    public void hienThiThongTin() {
        System.out.println("Ma sinh vien: " + maSinhVien);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Tuoi: " + tuoi);
        System.out.println("Diem trung binh: " + diemTrungBinh);
        System.out.println("Hoc luc: " + xepLoaiHocLuc());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhập thông tin sinh viên
        System.out.print("Nhap ma sinh vien: ");
        String ma = sc.nextLine();

        System.out.print("Nhap ho ten: ");
        String ten = sc.nextLine();

        System.out.print("Nhap tuoi: ");
        int tuoi = sc.nextInt();

        System.out.print("Nhap diem trung binh: ");
        float diem = sc.nextFloat();

        // Tạo đối tượng sinh viên
        Bai10 sv = new Bai10(ma, ten, tuoi, diem);

        // Hiển thị thông tin
        System.out.println("\n=== THONG TIN SINH VIEN ===");
        sv.hienThiThongTin();

        sc.close();
    }
}
