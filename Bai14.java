
import java.util.ArrayList;
import java.util.Scanner;

public class Bai14 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Tạo danh sách số nguyên
        ArrayList<Integer> danhSach = new ArrayList<>();

        // Nhập số lượng phần tử
        System.out.print("Nhap so luong phan tu: ");
        int n = sc.nextInt();

        // Nhập các phần tử vào danh sách
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap so thu " + (i + 1) + ": ");
            int so = sc.nextInt();

            danhSach.add(so);
        }

        // Xuất danh sách
        System.out.println("\nDanh sach vua nhap:");

        for (int i = 0; i < danhSach.size(); i++) {
            System.out.print(danhSach.get(i) + " ");
        }

        // Xuất số lượng phần tử
        System.out.println("\nSo luong phan tu: " + danhSach.size());

        sc.close();
    }
}
