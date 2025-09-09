import java.time.LocalDate;

public class Main {
    public static void checkYear(int currentYear) {
        //Task 1
        if (currentYear % 4 == 0 && currentYear % 100 != 0 || currentYear % 400 == 0) {
            System.out.println(currentYear + " год - високосным год");
        } else {
            System.out.println(currentYear + " год - невисокосный год");
        }
    }

    public static void checkDeviceYear(int deviceYear, int clientOS) {
        //Task 2
        if (clientOS == 1 && deviceYear >= 2015) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else if (clientOS == 1 && deviceYear <= 2014) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else if (clientOS == 0 && deviceYear >= 2015) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        }
    }

    public static int checkDelivery(int deliveryDistance) {
        //Task 3
        int deliveryDays = 0;
        if (deliveryDistance < 20) {
            deliveryDays = deliveryDays + 1;
        } else  if (deliveryDistance <= 60) {
            deliveryDays = deliveryDays + 2;
        } else if (deliveryDistance <= 100) {
            deliveryDays = deliveryDays + 3;
        }
        else {
            deliveryDays = 0;
        }
        return deliveryDays;
    }

    public static void main(String[] args) {
        //Task 1
        System.out.println("Task 1");
        int year = 2021;
        checkYear(year);
        //Task 2
        System.out.println("Task 2");
        int currentYear = LocalDate.now().getYear();
        int clientOS = 1;
        checkDeviceYear(currentYear, clientOS);
        //Task 3
        System.out.println("Task 3");
        int deliveryDistance = 95;
        int deliveryDays = checkDelivery(deliveryDistance);
        if (deliveryDays == 0) {
            System.out.println("Свыше 100 км нет доставки");
        } else {
            System.out.println("Потребуется дней: " + deliveryDays);
        }
    }
}