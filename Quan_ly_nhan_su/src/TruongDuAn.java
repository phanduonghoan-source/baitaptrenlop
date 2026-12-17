public class TruongDuAn extends NhanVien {
    private int soNamKinhNghiem;

    public TruongDuAn(String maNV, String hoTen, double luongCoBan, int soNamKinhNghiem) {
        super(maNV, hoTen, luongCoBan);
        this.soNamKinhNghiem = Math.max(0, soNamKinhNghiem);
    }

    public int getSoNamKinhNghiem() {
        return soNamKinhNghiem;
    }

    public void setSoNamKinhNghiem(int soNamKinhNghiem) {
        this.soNamKinhNghiem = Math.max(0, soNamKinhNghiem);
    }

    @Override
    public void lamViec() {
        System.out.println("  - Công việc: Quản lý tiến độ team.");
    }

    @Override
    public double tinhLuong() {
        return getLuongCoBan() + soNamKinhNghiem * 1000000;
    }
}