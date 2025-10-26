public static void checkingLeapYear(int year){
    //  Задача 1.1
    // проверяем високосный год или нет
    if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
        System.out.println(year + " год является високосным");
    } else {
        System.out.println(year + " год не является високосным");
    }
}
public static void suggestOperatingSystemVersion (int clientOS, int clientDeviceYear) {
    // Задача 2,1
    int currentYear = LocalDate.now().getYear(); // Текущий год (например, 2025)

    String message;
    if (clientOS == 0) {
        message = "Установите версию приложения для iOS по ссылке";
    } else { // clientOS == 1 (Android)
        message = "Установите версию приложения для Android по ссылке";
    }
    // если устройство старое
    if (clientDeviceYear < 2025) {
        message = message.replace("версию", "облегченную версию");
    }

    System.out.println(message);
}
public static void calculateDeliveryDays(int  deliveryDistance) {
    int days = 0;

    if (deliveryDistance <= 20) {
        days = 1;
    } else if (deliveryDistance <= 60) {
        days = 2;
    } else if (deliveryDistance <= 100) {
        days = 3;
    } else {
        System.out.println("Доставка недоступна");
        return;
    }

    System.out.println("Потребуется дней: " + days);
}

void main() {
    //Задача 1,2
    System.out.println("Task 1");
    System.out.println();
    checkingLeapYear (1900);
    checkingLeapYear(2000);
    checkingLeapYear(2024);

    // Задача 2,2
    System.out.println();
    System.out.println("Task 2");
    System.out.println();
    suggestOperatingSystemVersion(0, 2024);
    suggestOperatingSystemVersion(0, 2025);
    suggestOperatingSystemVersion(0, 2026);
    suggestOperatingSystemVersion(1, 2024);
    suggestOperatingSystemVersion(1, 2025);
    suggestOperatingSystemVersion(1, 2026);

    // Задача 3,2
    System.out.println();
    System.out.println("Task 3");
    System.out.println();
    calculateDeliveryDays(5);
    calculateDeliveryDays(25);
    calculateDeliveryDays(65);
    calculateDeliveryDays(101);
}