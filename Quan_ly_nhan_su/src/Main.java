import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static ArrayList<NhanVien> danhSachNV = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        danhSachNV.add(new LapTrinhVien("NV01", "Nguyen Van A", 13000000, 10)); // 13tr + 10*200k = 15.000.000
        danhSachNV.add(new KiemThuVien("NV02", "Tran Thi B", 11500000, 20));   // 11.5tr + 20*50k = 12.500.000

        int chon;
        do {
            System.out.println("\n===== QUẢN LÝ NHÂN SỰ TECH MASTER =====");
            System.out.println("1. Thêm nhân viên");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Tìm kiếm nhân viên (theo Mã hoặc Tên)");
            System.out.println("4. Cập nhật lương cơ bản");
            System.out.println("5. Xóa nhân viên theo Mã");
            System.out.println("6. Bảng lương & Công việc (Đa hình)");
            System.out.println("7. Thoát");
            System.out.print("Chọn chức năng (1-7): ");

            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    themNhanVien();
                    break;
                case 2:
                    hienThiDanhSach();
                    break;
                case 3:
                    timKiemNhanVien();
                    break;
                case 4:
                    capNhatLuong();
                    break;
                case 5:
                    xoaNhanVien();
                    break;
                case 6:
                    bangLuongVaCongViec();
                    break;
                case 7:
                    System.out.println("Đã thoát chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại!");
            }
        } while (chon != 7);
    }


    private static String formatTien(double soTien) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.getDefault());
        symbols.setGroupingSeparator('.');
        DecimalFormat df = new DecimalFormat("#,###", symbols);
        return df.format(soTien) + " VNĐ";
    }


    private static void themNhanVien() {
        System.out.print("Chọn chức vụ (1: Lập trình viên | 2: Kiểm thử viên | 3: Trưởng dự án): ");
        int loai = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập mã nhân viên: ");
        String maNV = sc.nextLine();


        for (NhanVien nv : danhSachNV) {
            if (nv.getMaNV().equalsIgnoreCase(maNV)) {
                System.out.println("Mã nhân viên đã tồn tại!");
                return;
            }
        }

        System.out.print("Nhập họ tên: ");
        String hoTen = sc.nextLine();
        System.out.print("Nhập lương cơ bản: ");
        double luongCB = Double.parseDouble(sc.nextLine());

        switch (loai) {
            case 1:
                System.out.print("Nhập số giờ OT: ");
                int gioOT = Integer.parseInt(sc.nextLine());
                danhSachNV.add(new LapTrinhVien(maNV, hoTen, luongCB, gioOT));
                break;
            case 2:
                System.out.print("Nhập số lỗi phát hiện: ");
                int soLoi = Integer.parseInt(sc.nextLine());
                danhSachNV.add(new KiemThuVien(maNV, hoTen, luongCB, soLoi));
                break;
            case 3:
                System.out.print("Nhập số năm kinh nghiệm: ");
                int namKN = Integer.parseInt(sc.nextLine());
                danhSachNV.add(new TruongDuAn(maNV, hoTen, luongCB, namKN));
                break;
            default:
                System.out.println("Chức vụ không hợp lệ!");
                return;
        }
        System.out.println("Thêm nhân viên thành công!");
    }


    private static void hienThiDanhSach() {
        if (danhSachNV.isEmpty()) {
            System.out.println("Danh sách nhân viên trống!");
            return;
        }
        System.out.println("\n--- DANH SÁCH NHÂN VIÊN ---");
        for (NhanVien nv : danhSachNV) {
            System.out.printf("Mã: %-6s | Tên: %-18s | Chức vụ: %-14s | Thực lĩnh: %s\n",
                    nv.getMaNV(), nv.getHoTen(), nv.getClass().getSimpleName(), formatTien(nv.tinhLuong()));
        }
    }


    private static void timKiemNhanVien() {
        System.out.print("Nhập Mã NV hoặc Tên cần tìm: ");
        String tuKhoa = sc.nextLine().toLowerCase();
        boolean timThay = false;

        for (NhanVien nv : danhSachNV) {
            if (nv.getMaNV().toLowerCase().contains(tuKhoa) || nv.getHoTen().toLowerCase().contains(tuKhoa)) {
                nv.inThongTin();
                System.out.println("  - Thực lĩnh: " + formatTien(nv.tinhLuong()));
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Không tìm thấy nhân viên phù hợp!");
        }
    }


    private static void capNhatLuong() {
        System.out.print("Nhập Mã NV cần cập nhật lương: ");
        String maNV = sc.nextLine();

        for (NhanVien nv : danhSachNV) {
            if (nv.getMaNV().equalsIgnoreCase(maNV)) {
                System.out.print("Nhập lương cơ bản mới: ");
                double luongMoi = Double.parseDouble(sc.nextLine());
                nv.setLuongCoBan(luongMoi);
                System.out.println("Cập nhật lương thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy mã nhân viên: " + maNV);
    }


    private static void xoaNhanVien() {
        System.out.print("Nhập Mã NV cần xóa: ");
        String maNV = sc.nextLine();

        boolean daXoa = danhSachNV.removeIf(nv -> nv.getMaNV().equalsIgnoreCase(maNV));
        if (daXoa) {
            System.out.println("Đã xóa nhân viên có mã " + maNV);
        } else {
            System.out.println("Không tìm thấy mã nhân viên: " + maNV);
        }
    }


    private static void bangLuongVaCongViec() {
        if (danhSachNV.isEmpty()) {
            System.out.println("Danh sách nhân viên trống!");
            return;
        }
        System.out.println("\n--- BẢNG LƯƠNG & CÔNG VIỆC ---");
        for (NhanVien nv : danhSachNV) {
            nv.inThongTin();
            nv.lamViec();
            System.out.println("  - Thực lĩnh: " + formatTien(nv.tinhLuong()));
            System.out.println();
        }
    }
}