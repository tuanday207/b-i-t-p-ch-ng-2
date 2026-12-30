
import java.util.Scanner;

public class Bai4 {
    String ten;
    double diemToan;
    double diemHoa;

    // Constructor dùng để khởi tạo thông tin sinh viên
    public Bai4(String ten, double diemToan, double diemHoa) {
        this.ten = ten;
        this.diemToan = diemToan;
        this.diemHoa = diemHoa;
    }

    // Phương thức tính điểm trung bình
    public double tinhDiemTrungBinh() {
        return (diemToan + diemHoa) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhập thông tin sinh viên
        System.out.print("Nhap ho ten sinh vien: ");
        String ten = sc.nextLine();

        System.out.print("Nhap diem Toan: ");
        double diemToan = sc.nextDouble();

        System.out.print("Nhap diem Hoa: ");
        double diemHoa = sc.nextDouble();

        // Tạo đối tượng sinh viên
        Bai4 sv = new Bai4(ten, diemToan, diemHoa);

        // Xuất thông tin
        System.out.println("\n--- THONG TIN SINH VIEN ---");
        System.out.println("Ho ten: " + sv.ten);
        System.out.println("Diem Toan: " + sv.diemToan);
        System.out.println("Diem Hoa: " + sv.diemHoa);
        System.out.println("Diem trung binh: " + sv.tinhDiemTrungBinh());

        sc.close();
    }
}
