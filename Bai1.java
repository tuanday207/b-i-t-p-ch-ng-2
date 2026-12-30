
public class Bai1 {
    int x, y;

    public Bai1() {
        x = 0;
        y = 0;
    }

    public void khoi_gan(int a, int b) {
        x = a;
        y = b;
    }

    public void di_chuyen(int dx, int dy) {
        x += dx;
        y += dy;
    }

    public void hien_thi() {
        System.out.println("Toa do: (" + x + ", " + y + ")");
    }

    public static void main(String[] args) {
        Bai1 p1 = new Bai1();

        p1.hien_thi();

        p1.khoi_gan(3, 5);
        p1.hien_thi();

        p1.di_chuyen(2, 5);
        p1.hien_thi();
    }
}
