package Session09;

class Employee {
    protected String ten;
    protected double luongCoBan;

    public Employee(String ten, double luongCoBan) {
        this.ten = ten;
        this.luongCoBan = luongCoBan;
    }
}

class Manager extends Employee {
    private String phongBan;

    public Manager(String ten, double luongCoBan, String phongBan) {
        super(ten, luongCoBan);
        this.phongBan = phongBan;
    }

    public void hienThiThongTin() {
        System.out.println("Tên: " + ten);
        System.out.println("Lương cơ bản: " + luongCoBan);
        System.out.println("Phòng ban: " + phongBan);
    }
}

public class bai3 {
    public static void main(String[] args) {
        Manager m = new Manager("Nguyễn Văn B", 15000000, "IT");
        m.hienThiThongTin();
    }
}
