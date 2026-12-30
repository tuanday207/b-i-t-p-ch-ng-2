import java.util.ArrayList;
import java.util.Scanner;

public class Bai16 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Tạo danh sách lưu họ tên sinh viên
        ArrayList<String> danhSach = new ArrayList<>();

        // Nhập số lượng sinh viên
        System.out.print("Nhap so luong sinh vien: ");
        int n = sc.nextInt();

        // Xóa ký tự xuống dòng còn lại sau nextInt()
        sc.nextLine();

        // Nhập họ tên sinh viên
        for (int i = 0; i < n; i++) {

            System.out.print("Nhap ho ten sinh vien thu " + (i + 1) + ": ");

            String hoTen = sc.nextLine();

            danhSach.add(hoTen);
        }

        // Xuất danh sách sinh viên
        System.out.println("\nDanh sach sinh vien:");

        for (int i = 0; i < danhSach.size(); i++) {

            System.out.println((i + 1) + ". " + danhSach.get(i));
        }

        // Đếm số lượng sinh viên
        System.out.println("Tong so sinh vien: " + danhSach.size());

        sc.close();
    }
}