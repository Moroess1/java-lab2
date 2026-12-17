import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n================ ЛАБОРАТОРНАЯ РАБОТА №2 (ВАРИАНТ 7) ================");
            System.out.println("1. Выполнить все обязательные демонстрационные примеры по заданию");
            System.out.println("2. Интерактивный тест: Сущность Имя (Задание 1.3)");
            System.out.println("3. Интерактивный тест: Сущность Время (Задания 1.4, 4.4, 5.4)");
            System.out.println("4. Интерактивный тест: Сотрудники и отделы (Задания 2.4, 3.4)");
            System.out.println("0. Выход");

            int choice = readIntInRange("Выберите пункт меню: ", 0, 4);

            switch (choice) {
                case 1 -> runMandatoryDemo();
                case 2 -> interactiveNameTest();
                case 3 -> interactiveTimeTest();
                case 4 -> interactiveDepartmentTest();
                case 0 -> {
                    System.out.println("Завершение работы программы.");
                    return;
                }
            }
        }
    }

    private static void runMandatoryDemo() {
        System.out.println("\n--- ЗАДАНИЕ: ИМЕНА ---");
        Name n1 = new Name(null, "Клеопатра", null);
        Name n2 = new Name("Пушкин", "Александр", "Сергеевич");
        Name n3 = new Name("Маяковский", "Владимир", null);
        System.out.println("1) " + n1);
        System.out.println("2) " + n2);
        System.out.println("3) " + n3);

        System.out.println("\n--- ЗАДАНИЕ: ВРЕМЯ (секнулды) ---");
        Time t1 = new Time(10);
        Time t2 = new Time(10000);
        Time t3 = new Time(100000);
        System.out.println("10 сек     -> " + t1);
        System.out.println("10000 сек  -> " + t2);
        System.out.println("100000 сек -> " + t3);

        System.out.println("\n--- ЗАДАНИЕ: СОТРУДНИКИ И ОТДЕЛЫ ---");
        Department itDept = new Department("IT");
        Employee petrov = new Employee("Петров", itDept);
        Employee kozlov = new Employee("Козлов", itDept);
        Employee sidorov = new Employee("Сидоров", itDept);
        itDept.setBoss(kozlov);

        System.out.println(petrov);
        System.out.println(kozlov);
        System.out.println(sidorov);

        System.out.println("\nСписок всех сотрудников отдела (получен через ссылку на Петрова):");
        for (Employee emp : petrov.getDepartment().getEmployees()) {
            System.out.println(" - " + emp.getName());
        }

        System.out.println("\n--- ЗАДАНИЕ: СОЗДАЕМ ВРЕМЯ (перегрузка конструкторов) ---");
        Time t4 = new Time(10000);
        Time t5 = new Time(2, 3, 5);
        System.out.println("10000 секунд         -> " + t4);
        System.out.println("2 часа, 3 мин, 5 сек -> " + t5);

        System.out.println("\n--- ЗАДАНИЕ: СКОЛЬКО СЕЙЧАС ВРЕМЕНИ? ---");
        Time tHour = new Time(34056);
        Time tMinute = new Time(4532);
        Time tSecond = new Time(123);
        System.out.println("Время 34056 (" + tHour + ") -> текущий час: " + tHour.getHour());
        System.out.println("Время 4532  (" + tMinute + ") -> минут с начала часа: " + tMinute.getMinute());
        System.out.println("Время 123   (" + tSecond + ") -> секунд с начала минуты: " + tSecond.getSecond());
    }

    private static void interactiveNameTest() {
        System.out.println("\n--- Создание объекта Имя (оставьте поле пустым, если не требуется) ---");
        System.out.print("Введите фамилию: ");
        String last = scanner.nextLine();
        System.out.print("Введите личное имя: ");
        String first = scanner.nextLine();
        System.out.print("Введите отчество: ");
        String patr = scanner.nextLine();

        Name customName = new Name(last, first, patr);
        String result = customName.toString();
        if (result.isEmpty()) {
            System.out.println("Результат: <пустое имя>");
        } else {
            System.out.println("Результат: " + result);
        }
    }

    private static void interactiveTimeTest() {
        System.out.println("\n--- Создание объекта Время ---");
        System.out.println("1. Задать количеством секунд с начала суток");
        System.out.println("2. Задать часами, минутами и секундами");
        int mode = readIntInRange("Выберите способ (1 или 2): ", 1, 2);

        Time time;
        if (mode == 1) {
            int sec = readNonNegativeInt("Введите количество секунд: ");
            time = new Time(sec);
        } else {
            int h = readNonNegativeInt("Введите часы: ");
            int m = readNonNegativeInt("Введите минуты: ");
            int s = readNonNegativeInt("Введите секунды: ");
            time = new Time(h, m, s);
        }

        System.out.println("Текстовое представление: " + time);
        System.out.println("Текущий час: " + time.getHour());
        System.out.println("Минут с начала часа: " + time.getMinute());
        System.out.println("Секунд с начала минуты: " + time.getSecond());
    }

    private static void interactiveDepartmentTest() {
        System.out.println("\n--- Создание отдела и сотрудников ---");
        String deptName = readNonEmptyString("Введите название отдела: ");
        Department dept = new Department(deptName);

        int count = readIntInRange("Сколько сотрудников добавить (от 1 до 10)? ", 1, 10);
        Employee[] staff = new Employee[count];

        for (int i = 0; i < count; i++) {
            String empName = readNonEmptyString("Введите фамилию сотрудника #" + (i + 1) + ": ");
            staff[i] = new Employee(empName, dept);
        }

        int bossIndex = readIntInRange("Укажите номер начальника отдела (1.." + count + "): ", 1, count) - 1;
        dept.setBoss(staff[bossIndex]);

        System.out.println("\nИнформация о сотрудниках:");
        for (Employee e : staff) {
            System.out.println(" * " + e);
        }

        System.out.println("\nПроверка списка отдела через первого сотрудника (" + staff[0].getName() + "):");
        for (Employee e : staff[0].getDepartment().getEmployees()) {
            System.out.println(" - " + e.getName());
        }
    }

    // --- Методы валидации пользовательского ввода ---

    private static int readNonNegativeInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value < 0) {
                    System.out.println("Ошибка: число должно быть неотрицательным. Попробуйте снова.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите корректное целое число.");
            }
        }
    }

    private static int readIntInRange(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value < min || value > max) {
                    System.out.printf("Ошибка: введите число от %d до %d.%n", min, max);
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите корректное целое число.");
            }
        }
    }

    private static String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Ошибка: строка не может быть пустой.");
        }
    }
}