import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<SanPham> danhSach = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);
    private static double tongDoanhThu = 0;

    public static void main(String[] args) {

        danhSach.add(new DienTu("SP01", "Laptop Dell", 15000000, 10, 24));
        danhSach.add(new ThucPham("SP02", "Sữa tươi Vinamilk", 35000, 50, "20/12/2026"));
        danhSach.add(new DoGiaDung("SP03", "Nồi cơm điện", 850000, 15, "Nhựa & Hợp kim"));

        int chon;
        do {
            System.out.println("\n========== QUẢN LÝ BÁN HÀNG CỬA HÀNG ==========");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Tìm kiếm");
            System.out.println("4. Cập nhật");
            System.out.println("5. Xóa");
            System.out.println("6. Bán hàng");
            System.out.println("7. Thống kê bán hàng và kho");
            System.out.println("8. Thoát");
            System.out.print("Chọn chức năng (1-8): ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1 -> themSanPham();
                case 2 -> hienThiDanhSach();
                case 3 -> timKiem();
                case 4 -> capNhat();
                case 5 -> xoaSanPham();
                case 6 -> banHang();
                case 7 -> thongKe();
                case 8 -> System.out.println("Đã thoát chương trình!");
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (chon != 8);
    }

    private static void themSanPham() {
        System.out.println("\n--- THÊM SẢN PHẨM ---");
        System.out.println("1. Điện tử | 2. Thực phẩm | 3. Đồ gia dụng");
        System.out.print("Chọn loại: ");
        int loai = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập mã SP: ");
        String ma = sc.nextLine();
        if (timTheoMa(ma) != null) {
            System.out.println("Mã sản phẩm đã tồn tại!");
            return;
        }
        System.out.print("Nhập tên SP: ");
        String ten = sc.nextLine();
        System.out.print("Nhập giá bán: ");
        double gia = Double.parseDouble(sc.nextLine());
        System.out.print("Nhập số lượng tồn: ");
        int sl = Integer.parseInt(sc.nextLine());

        switch (loai) {
            case 1 -> {
                System.out.print("Nhập thời gian bảo hành (tháng): ");
                int bh = Integer.parseInt(sc.nextLine());
                danhSach.add(new DienTu(ma, ten, gia, sl, bh));
            }
            case 2 -> {
                System.out.print("Nhập ngày hết hạn: ");
                String hsd = sc.nextLine();
                danhSach.add(new ThucPham(ma, ten, gia, sl, hsd));
            }
            case 3 -> {
                System.out.print("Nhập chất liệu: ");
                String cl = sc.nextLine();
                danhSach.add(new DoGiaDung(ma, ten, gia, sl, cl));
            }
            default -> {
                System.out.println("Loại sản phẩm không hợp lệ!");
                return;
            }
        }
        System.out.println("Thêm sản phẩm thành công!");
    }

    private static void hienThiDanhSach() {
        System.out.println("\n--- DANH SÁCH SẢN PHẨM ---");
        if (danhSach.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }
        for (SanPham sp : danhSach) {
            sp.inThongTin();
        }
    }

    private static void timKiem() {
        System.out.print("\nNhập mã hoặc tên cần tìm: ");
        String key = sc.nextLine().toLowerCase();
        boolean found = false;
        for (SanPham sp : danhSach) {
            if (sp.getMaSP().toLowerCase().contains(key) || sp.getTenSP().toLowerCase().contains(key)) {
                sp.inThongTin();
                found = true;
            }
        }
        if (!found) System.out.println("Không tìm thấy sản phẩm nào!");
    }

    private static void capNhat() {
        System.out.print("\nNhập mã sản phẩm cần sửa: ");
        String ma = sc.nextLine();
        SanPham sp = timTheoMa(ma);
        if (sp == null) {
            System.out.println("Không tìm thấy sản phẩm!");
            return;
        }
        System.out.print("Nhập tên mới: ");
        sp.setTenSP(sc.nextLine());
        System.out.print("Nhập giá bán mới: ");
        sp.setGiaBan(Double.parseDouble(sc.nextLine()));
        System.out.print("Nhập số lượng tồn mới: ");
        sp.setSoLuongTon(Integer.parseInt(sc.nextLine()));
        System.out.println("Cập nhật thành công!");
    }

    private static void xoaSanPham() {
        System.out.print("\nNhập mã sản phẩm cần xóa: ");
        String ma = sc.nextLine();
        SanPham sp = timTheoMa(ma);
        if (sp == null) {
            System.out.println("Không tìm thấy sản phẩm!");
            return;
        }
        danhSach.remove(sp);
        System.out.println("Xóa sản phẩm thành công!");
    }

    private static void banHang() {
        System.out.println("\n========== TECH MASTER - BÁN HÀNG ==========");
        System.out.print("Nhập mã sản phẩm: ");
        String ma = sc.nextLine();
        SanPham sp = timTheoMa(ma);
        if (sp == null) {
            System.out.println("Không tìm thấy sản phẩm!");
            return;
        }

        System.out.print("Nhập số lượng cần bán: ");
        int slBan = Integer.parseInt(sc.nextLine());
        if (slBan <= 0 || slBan > sp.getSoLuongTon()) {
            System.out.println("Số lượng bán không hợp lệ hoặc không đủ hàng trong kho!");
            return;
        }

        System.out.println("\nThông tin sản phẩm:");
        System.out.printf("[%s] %s (%s)\n", sp.getMaSP(), sp.getTenSP(), sp.layLoaiSanPham());
        System.out.printf("- Giá bán: %,.0f VNĐ\n", sp.getGiaBan());
        System.out.printf("- Số lượng trước khi bán: %d\n", sp.getSoLuongTon());

        double tongTien = sp.getGiaBan() * slBan;
        sp.setSoLuongTon(sp.getSoLuongTon() - slBan);
        tongDoanhThu += tongTien;

        System.out.println("\n========== HÓA ĐƠN ==========");
        System.out.println("Sản phẩm: " + sp.getTenSP());
        System.out.println("Số lượng: " + slBan);
        System.out.printf("Đơn giá: %,.0f VNĐ\n", sp.getGiaBan());
        System.out.printf("Tổng thanh toán: %,.0f VNĐ\n", tongTien);
        System.out.println("\nSố lượng tồn kho còn lại: " + sp.getSoLuongTon());
        System.out.println("Bán hàng thành công!");
    }

    private static void thongKe() {
        int tongSP = 0, demDienTu = 0, demThucPham = 0, demGiaDung = 0;
        double tongGiaTriTon = 0;

        for (SanPham sp : danhSach) {
            tongSP += sp.getSoLuongTon();
            tongGiaTriTon += sp.tinhGiaTriTonKho();
            if (sp instanceof DienTu) demDienTu += sp.getSoLuongTon();
            else if (sp instanceof ThucPham) demThucPham += sp.getSoLuongTon();
            else if (sp instanceof DoGiaDung) demGiaDung += sp.getSoLuongTon();
        }

        System.out.println("\n--- THỐNG KÊ BÁN HÀNG VÀ KHO ---");
        System.out.println("Tổng số lượng sản phẩm trong kho: " + tongSP);
        System.out.printf("Tổng giá trị hàng tồn kho: %,.0f VNĐ\n", tongGiaTriTon);
        System.out.println("Số lượng theo loại:");
        System.out.println("  - Điện tử: " + demDienTu);
        System.out.println("  - Thực phẩm: " + demThucPham);
        System.out.println("  - Đồ gia dụng: " + demGiaDung);
        System.out.printf("Tổng doanh thu bán hàng: %,.0f VNĐ\n", tongDoanhThu);
    }

    private static SanPham timTheoMa(String ma) {
        for (SanPham sp : danhSach) {
            if (sp.getMaSP().equalsIgnoreCase(ma)) {
                return sp;
            }
        }
        return null;
    }
}