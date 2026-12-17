import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;

public class Main {

    static String formatTien(double so) {
        return String.format("%,.0f", so).replace(',', '.');
    }

    public static void main(String[] args) {

        ArrayList<Game> dsGame = new ArrayList<>();
        dsGame.add(new GameOffline("G01", "Pixel Quest", 100000, 150));
        dsGame.add(new GameOnline("G02", "Dragon Arena", 50000, 300));
        dsGame.add(new GameMobile("G03", "Magic Farm", 0, 500));

        double tongDoanhThu = 0;

        for (Game g : dsGame) {
            g.inThongTin();
            System.out.println(" (" + g.getClass().getSimpleName() + "):");
            g.choiGame();                       // Java tự gọi đúng hàm của lớp con
            double dt = g.tinhDoanhThu();       // đa hình
            System.out.println("  - Doanh thu: " + formatTien(dt) + " VNĐ");
            System.out.println();
            tongDoanhThu += dt;                 // 3. cộng dồn tổng doanh thu
        }

        System.out.println("Tổng doanh thu: " + formatTien(tongDoanhThu) + " VNĐ");
    }
}