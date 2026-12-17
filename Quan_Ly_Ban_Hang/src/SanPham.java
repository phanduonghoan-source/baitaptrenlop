public abstract class SanPham {
    private String maSP;
    private String tenSP;
    private double giaBan;
    private int soLuongTon;

    public SanPham(String maSP, String tenSP, double giaBan, int soLuongTon) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        setGiaBan(giaBan);
        setSoLuongTon(soLuongTon);
    }

    public String getMaSP() {
        return maSP;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public String getTenSP() {
        return tenSP;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public double getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(double giaBan) {
        if (giaBan > 0) {
            this.giaBan = giaBan;
        } else {
            System.out.println("Lỗi: Giá bán phải > 0!");
            this.giaBan = 1;
        }
    }

    public int getSoLuongTon() {
        return soLuongTon;
    }

    public void setSoLuongTon(int soLuongTon) {
        if (soLuongTon >= 0) {
            this.soLuongTon = soLuongTon;
        } else {
            System.out.println("Lỗi: Số lượng tồn phải >= 0!");
            this.soLuongTon = 0;
        }
    }

    public void inThongTin() {
        System.out.printf("[%s] %s (%s) | Giá bán: %,.0f VNĐ | Tồn kho: %d\n",
                maSP, tenSP, layLoaiSanPham(), giaBan, soLuongTon);
    }

    public abstract double tinhGiaTriTonKho();
    public abstract String layLoaiSanPham();
}