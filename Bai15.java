import java.util.ArrayList;
import java.util.Scanner;

public class Bai15 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Tạo danh sách lưu các số thực
        ArrayList<Double> danhSach = new ArrayList<>();

        // Nhập số lượng phần tử
        System.out.print("Nhap so luong phan tu: ");
        int n = sc.nextInt();

        // Nhập các số thực vào danh sách
        for (int i = 0; i < n; i++) {

            System.out.print("Nhap so thu " + (i + 1) + ": ");
            double so = sc.nextDouble();

            danhSach.add(so);
        }

        // Khởi tạo biến tổng
        double tong = 0;

        // Xuất danh sách và tính tổng
        System.out.println("\nDanh sach vua nhap:");

        for (int i = 0; i < danhSach.size(); i++) {

            System.out.print(danhSach.get(i) + " ");

            tong += danhSach.get(i);
        }

        // Tính trung bình
        double trungBinh = 0;

        if (danhSach.size() > 0) {
            trungBinh = tong / danhSach.size();
        }

        // Xuất kết quả
        System.out.println("\nTong cac phan tu: " + tong);

        System.out.println("Trung binh: " + trungBinh);

        sc.close();
    }
}