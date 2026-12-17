public class Employee {
    private String name;
    private Department department;

    public Employee(String name, Department department) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя сотрудника не может быть пустым.");
        }
        this.name = name.trim();
        setDepartment(department);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя сотрудника не может быть пустым.");
        }
        this.name = name.trim();
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department newDepartment) {
        if (this.department == newDepartment) {
            return;
        }
        if (this.department != null) {
            this.department.removeEmployeeInternal(this);
        }
        this.department = newDepartment;
        if (newDepartment != null) {
            newDepartment.addEmployeeInternal(this);
        }
    }

    @Override
    public String toString() {
        if (department == null) {
            return name + " (не прикреплен к отделу)";
        }
        if (department.getBoss() == this) {
            return name + " начальник отдела " + department.getName();
        }
        String bossName = (department.getBoss() != null)
                ? department.getBoss().getName()
                : "не назначен";
        return name + " работает в отделе " + department.getName() + ", начальник которого " + bossName;
    }
}