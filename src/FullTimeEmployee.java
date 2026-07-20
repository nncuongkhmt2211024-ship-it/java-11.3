public class FullTimeEmployee extends Employee implements BonusEligible {
    private double baseSalary;

    public FullTimeEmployee(int id, String name, double baseSalary) {
        super(id, name); // Gọi constructor của lớp cha Employee
        this.baseSalary = baseSalary;
    }

    @Override
    public double calculateSalary() {
        return baseSalary;
    }

    @Override
    public double calculateBonus() {
        return baseSalary * 0.10; // Thưởng 10% lương cơ bản
    }

    @Override
    public void showInfo() {
        super.showInfo(); // Gọi phương thức in thông tin của lớp cha
        System.out.println("Loại: Full-time | Lương cơ bản: " + baseSalary + " VND");
    }
}