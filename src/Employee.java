public abstract class Employee {
    protected int id;
    protected String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Phương thức trừu tượng tính lương (các lớp con phải tự triển khai)
    public abstract double calculateSalary();

    // Phương thức chung in thông tin cơ bản
    public void showInfo() {
        System.out.println("ID: " + id + " | Tên: " + name);
    }
}