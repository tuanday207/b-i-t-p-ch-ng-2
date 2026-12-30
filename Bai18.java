import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Bai18 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Tạo danh sách lưu họ tên
        ArrayList<String> danhSach = new ArrayList<>();

        int chon;

        // Hiển thị menu liên tục
        do {

            System.out.println("\n========== MENU ==========");
            System.out.println("1. Nhap danh sach ho ten");
            System.out.println("2. Xuat danh sach ho ten");
            System.out.println("3. Xao tron danh sach");
            System.out.println("4. Sap xep giam dan");
            System.out.println("5. Tim va xoa ho ten");
            System.out.println("0. Thoat");
            System.out.println("==========================");

            System.out.print("Moi ban chon: ");
            chon = sc.nextInt();

            // Đọc bỏ ký tự xuống dòng
            sc.nextLine();

            switch (chon) {

                // Chức năng 1: Nhập danh sách
                case 1:

                    System.out.print("Nhap so luong ho ten: ");
                    int n = sc.nextInt();

                    sc.nextLine();

                    danhSach.clear();

                    for (int i = 0; i < n; i++) {

                        System.out.print("Nhap ho ten thu " + (i + 1) + ": ");

                        String hoTen = sc.nextLine();

                        danhSach.add(hoTen);
                    }

                    System.out.println("Da nhap danh sach thanh cong!");

                    break;

                // Chức năng 2: Xuất danh sách
                case 2:

                    System.out.println("\nDanh sach ho ten:");

                    if (danhSach.isEmpty()) {

                        System.out.println("Danh sach dang rong!");

                    } else {

                        for (int i = 0; i < danhSach.size(); i++) {

                            System.out.println((i + 1) + ". " + danhSach.get(i));
                        }
                    }

                    break;

                // Chức năng 3: Xáo trộn danh sách
                case 3:

                    Collections.shuffle(danhSach);

                    System.out.println("Da xao tron danh sach!");

                    break;

                // Chức năng 4: Sắp xếp giảm dần
                case 4:

                    Collections.sort(danhSach, Collections.reverseOrder());

                    System.out.println("Da sap xep danh sach giam dan!");

                    break;

                // Chức năng 5: Tìm và xóa họ tên
                case 5:

                    System.out.print("Nhap ho ten can tim va xoa: ");

                    String tenCanXoa = sc.nextLine();

                    boolean timThay = danhSach.removeIf(
                        ten -> ten.equalsIgnoreCase(tenCanXoa)
                    );

                    if (timThay) {

                        System.out.println("Da tim thay va xoa ho ten!");

                    } else {

                        System.out.println("Khong tim thay ho ten!");
                    }

                    break;

                // Chức năng 0: Thoát
                case 0:

                    System.out.println("Da thoat chuong trinh!");

                    break;

                // Trường hợp nhập sai lựa chọn
                default:

                    System.out.println("Lua chon khong hop le!");

                    break;
            }

        } while (chon != 0);

        sc.close();
    }
}