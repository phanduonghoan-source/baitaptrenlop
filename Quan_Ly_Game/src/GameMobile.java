public class GameMobile extends Game {
    private int soLuotMuaVatPham;

    public GameMobile(String maGame, String tenGame, double giaBan, int soLuotMuaVatPham) {
        super(maGame, tenGame, giaBan);
        this.soLuotMuaVatPham = soLuotMuaVatPham;
    }

    public int getSoLuotMuaVatPham() { return soLuotMuaVatPham; }
    public void setSoLuotMuaVatPham(int soLuotMuaVatPham) { this.soLuotMuaVatPham = soLuotMuaVatPham; }

    @Override
    public double tinhDoanhThu() {
        return getGiaBan() + soLuotMuaVatPham * 20000;
    }

    @Override
    public void choiGame() {
        System.out.println("  - Cách chơi: Chơi trên điện thoại và mua vật phẩm trong game");
    }
}