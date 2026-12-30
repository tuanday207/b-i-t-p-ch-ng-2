import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Bai17 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Tạo danh sách số nguyên
        ArrayList<Integer> danhSach = new ArrayList<>();

        // Nhập số lượng phần tử
        System.out.print("Nhap so luong phan tu: ");
        int n = sc.nextInt();

        // Nhập các số nguyên
        for (int i = 0; i < n; i++) {

            System.out.print("Nhap so thu " + (i + 1) + ": ");

            int so = sc.nextInt();

            danhSach.add(so);
        }

        // Sắp xếp tăng dần
        Collections.sort(danhSach);

        System.out.println("\nDanh sach tang dan:");

        for (int i = 0; i < danhSach.size(); i++) {

            System.out.print(danhSach.get(i) + " ");
        }

        // Sắp xếp giảm dần
        Collections.sort(danhSach, Collections.reverseOrder());

        System.out.println("\nDanh sach giam dan:");

        for (int i = 0; i < danhSach.size(); i++) {

            System.out.print(danhSach.get(i) + " ");
        }

        sc.close();
    }
}