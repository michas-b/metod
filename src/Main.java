import java.time.LocalDate;

public class Main {
    public static void CheckLeapyear(int year) {
        if (year > 0 && year <= 9999) {
            if ((year % 400) == 0 && year >= 1584) {
                System.out.println(year + " год является високосным");
            } else if ((year % 100) == 0 && year >= 1584) {
                System.out.println(year + " год не является високосным");
            } else if ((year % 4) == 0 && year >= 1584) {
                System.out.println(year + " год является високосным");
            } else {
                System.out.println(year + " год не является високосным");
            }
        } else {
            System.out.println(year + " не является годом");
        }
    }

    public static void SelectionProgram(int clientOS, int clientDeviceYear) {
        int currentYear = LocalDate.now().getYear();
        String nameOS = "No name";
        switch (clientOS) {
            case 0:
                nameOS = "iOS";
                break;
            case 1:
                nameOS = "Android";
                break;
            default:
                System.out.println("Не верно определена ОС");
                break;
        }
        if (clientOS < 2 && clientOS >= 0) {
            if (clientDeviceYear > 2007 && clientDeviceYear <= currentYear) {
                if (clientDeviceYear >= 2015 && clientDeviceYear < currentYear) {
                    System.out.println("Установите версию приложения для " + nameOS + " по ссылке");
                } else {
                    System.out.println("Установите облегченную версию приложения для " + nameOS + " по ссылке");
                }
            } else {
                System.out.println("Не верно указан год для устройства " + nameOS);
            }
        }
    }

    public static void CalculationDeliveryDay(int deliveryDistance) {
        if (deliveryDistance < 20) {
            System.out.println("Потребуется " + 1 + " днь");
        } else if (deliveryDistance >= 20 && deliveryDistance < 60) {
            System.out.println("Потребуется " + 2 + "дня");
        } else if (deliveryDistance >= 60 && deliveryDistance < 100) {
            System.out.println("Потребуется " + 3 + " днея ");
        } else {
            System.out.println("Доставки нет");
        }

    }

    public static void main(String[] args) {
        // Задача 1
        CheckLeapyear(2020);
        // Задача 2
        SelectionProgram(1, 2016);
        // Задача 3
        CalculationDeliveryDay(45);
    }
}
