public class DoGiaDung extends SanPham {
    private String chatLieu;

    public DoGiaDung(String maSP, String tenSP, double giaBan, int soLuongTon, String chatLieu) {
        super(maSP, tenSP, giaBan, soLuongTon);
        this.chatLieu = chatLieu;
    }

    public String getChatLieu() {
        return chatLieu;
    }

    public void setChatLieu(String chatLieu) {
        this.chatLieu = chatLieu;
    }

    @Override
    public double tinhGiaTriTonKho() {
        return getGiaBan() * getSoLuongTon();
    }

    @Override
    public String layLoaiSanPham() {
        return "DoGiaDung";
    }

    @Override
    public void inThongTin() {
        super.inThongTin();
        System.out.println("   -> Chất liệu: " + chatLieu);
    }
}