public class Time {
    private static final int SECONDS_IN_DAY = 86400; // 24 * 3600
    private int seconds;

    // Единственный конструктор, выполняющий присваивание
    public Time(int seconds) {
        if (seconds < 0) {
            throw new IllegalArgumentException("Количество секунд не может быть отрицательным.");
        }
        this.seconds = seconds % SECONDS_IN_DAY;
    }

    // Перегруженный конструктор (делегирует выполнение первому)
    public Time(int hours, int minutes, int seconds) {
        this(validateAndToSeconds(hours, minutes, seconds));
    }

    private static int validateAndToSeconds(int hours, int minutes, int seconds) {
        if (hours < 0 || minutes < 0 || seconds < 0) {
            throw new IllegalArgumentException("Часы, минуты и секунды не могут быть отрицательными.");
        }
        return hours * 3600 + minutes * 60 + seconds;
    }

    public int getTotalSeconds() {
        return seconds;
    }

    // Задание 5.4: Какой сейчас час
    public int getHour() {
        return seconds / 3600;
    }

    // Задание 5.4: Сколько минут прошло с начала текущего часа
    public int getMinute() {
        return (seconds % 3600) / 60;
    }

    // Задание 5.4: Сколько секунд прошло с начала текущей минуты
    public int getSecond() {
        return seconds % 60;
    }

    @Override
    public String toString() {
        return String.format("%d:%02d:%02d", getHour(), getMinute(), getSecond());
    }
}