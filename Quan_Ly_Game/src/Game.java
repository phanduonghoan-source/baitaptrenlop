
public abstract class Game {

    private String maGame;
    private String tenGame;
    private double giaBan;

    public Game(String maGame, String tenGame, double giaBan) {
        this.maGame = maGame;
        this.tenGame = tenGame;
        setGiaBan(giaBan);
    }

    public String getMaGame() { return maGame; }
    public void setMaGame(String maGame) { this.maGame = maGame; }

    public String getTenGame() { return tenGame; }
    public void setTenGame(String tenGame) { this.tenGame = tenGame; }

    public double getGiaBan() { return giaBan; }
    public void setGiaBan(double giaBan) {
        if (giaBan >= 0) {
            this.giaBan = giaBan;
        } else {
            System.out.println("Giá bán không được âm! ");
            this.giaBan = 0;
        }
    }


    public void inThongTin() {
        System.out.print("[" + maGame + "] " + tenGame);
    }


    public abstract double tinhDoanhThu();
    public abstract void choiGame();
}