public class DienTu extends SanPham {
    private int thoiGianBaoHanh;

    public DienTu(String maSP, String tenSP, double giaBan, int soLuongTon, int thoiGianBaoHanh) {
        super(maSP, tenSP, giaBan, soLuongTon);
        this.thoiGianBaoHanh = thoiGianBaoHanh;
    }

    public int getThoiGianBaoHanh() {
        return thoiGianBaoHanh;
    }

    public void setThoiGianBaoHanh(int thoiGianBaoHanh) {
        this.thoiGianBaoHanh = thoiGianBaoHanh;
    }

    @Override
    public double tinhGiaTriTonKho() {
        return getGiaBan() * getSoLuongTon();
    }

    @Override
    public String layLoaiSanPham() {
        return "DienTu";
    }

    @Override
    public void inThongTin() {
        super.inThongTin();
        System.out.println("   -> Bảo hành: " + thoiGianBaoHanh + " tháng");
    }
}