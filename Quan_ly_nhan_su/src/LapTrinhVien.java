public class LapTrinhVien extends NhanVien {
    private int soGioOT;

    public LapTrinhVien(String maNV, String hoTen, double luongCoBan, int soGioOT) {
        super(maNV, hoTen, luongCoBan);
        this.soGioOT = Math.max(0, soGioOT);
    }

    public int getSoGioOT() {
        return soGioOT;
    }

    public void setSoGioOT(int soGioOT) {
        this.soGioOT = Math.max(0, soGioOT);
    }

    @Override
    public void lamViec() {
        System.out.println("  - Công việc: Viết code và fix bug.");
    }

    @Override
    public double tinhLuong() {
        return getLuongCoBan() + soGioOT * 200000;
    }
}