public abstract class NhanVien {
    private String maNV;
    private String hoTen;
    private double luongCoBan;

    public NhanVien() {
    }

    public NhanVien(String maNV, String hoTen, double luongCoBan) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        setLuongCoBan(luongCoBan); // Gọi setter để kiểm tra điều kiện >= 0
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public double getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(double luongCoBan) {
        if (luongCoBan >= 0) {
            this.luongCoBan = luongCoBan;
        } else {
            System.out.println("Cảnh báo: Lương cơ bản không được âm! Mặc định gán bằng 0.");
            this.luongCoBan = 0;
        }
    }


    public void inThongTin() {
        System.out.println("[" + maNV + "] " + hoTen + " (" + this.getClass().getSimpleName() + "):");
    }


    public abstract double tinhLuong();
    public abstract void lamViec();
}