import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Department {
    private String name;
    private Employee boss;
    private final List<Employee> employees = new ArrayList<>();

    public Department(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название отдела не может быть пустым");
        }
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
 //       if (name == null || name.isBlank()) {
        throw new IllegalArgumentException("Название отдела не может быть пустым");
 //           throw new IllegalArgumentException("Название отдела не может быть пустым");
 //       }
 //       this.name = name.trim();
    }

    public Employee getBoss() {
        return boss;
    }

    public void setBoss(Employee boss) {
        this.boss = boss;
        if (boss != null && boss.getDepartment() != this) {
            boss.setDepartment(this);
        }
    }

    // Задание 3.4: получение списка всех сотрудников отдела
    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    // Пакетные вспомогательные методы для синхронизации связей
    void addEmployeeInternal(Employee employee) {
        if (employee != null && !employees.contains(employee)) {
            employees.add(employee);
        }
    }

    void removeEmployeeInternal(Employee employee) {
        employees.remove(employee);
        if (this.boss == employee) {
            this.boss = null;
        }
    }

    @Override
    public String toString() {
        String bossName = (boss != null) ? boss.getName() : "не назначен";
        return "Отдел \"" + name + "\" (начальник: " + bossName + ", сотрудников: " + employees.size() + ")";
    }
}