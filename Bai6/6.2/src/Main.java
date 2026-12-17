public class Main {
    public static void main(String[] args) {

        GeometricObject hinhTron = new Circle(5.0);
        GeometricObject hinhChuNhat = new Rectangle(4.0, 6.0);

        System.out.println(hinhTron.toString());
        System.out.println("Diện tích hình tròn: " + hinhTron.getArea());
        System.out.println("Chu vi hình tròn: " + hinhTron.getPerimeter());

        System.out.println("--------------------");

        System.out.println(hinhChuNhat.toString());
        System.out.println("Diện tích HCN: " + hinhChuNhat.getArea());
        System.out.println("Chu vi HCN: " + hinhChuNhat.getPerimeter());
    }
}