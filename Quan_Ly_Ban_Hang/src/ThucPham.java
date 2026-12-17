public class ThucPham extends SanPham {
    private String ngayHetHan;

    public ThucPham(String maSP, String tenSP, double giaBan, int soLuongTon, String ngayHetHan) {
        super(maSP, tenSP, giaBan, soLuongTon);
        this.ngayHetHan = ngayHetHan;
    }

    public String getNgayHetHan() {
        return ngayHetHan;
    }

    public void setNgayHetHan(String ngayHetHan) {
        this.ngayHetHan = ngayHetHan;
    }

    @Override
    public double tinhGiaTriTonKho() {
        return getGiaBan() * getSoLuongTon();
    }

    @Override
    public String layLoaiSanPham() {
        return "ThucPham";
    }

    @Override
    public void inThongTin() {
        super.inThongTin();
        System.out.println("   -> Ngày hết hạn: " + ngayHetHan);
    }
}