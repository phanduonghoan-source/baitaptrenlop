
public class GameOffline extends Game {
    private int soBanDaBan;

    public GameOffline(String maGame, String tenGame, double giaBan, int soBanDaBan) {
        super(maGame, tenGame, giaBan);
        this.soBanDaBan = soBanDaBan;
    }

    public int getSoBanDaBan() { return soBanDaBan; }
    public void setSoBanDaBan(int soBanDaBan) { this.soBanDaBan = soBanDaBan; }

    @Override
    public double tinhDoanhThu() {
        return getGiaBan() * soBanDaBan;
    }

    @Override
    public void choiGame() {
        System.out.println("  - Cách chơi: Cài đặt và chơi trên máy tính");
    }
}