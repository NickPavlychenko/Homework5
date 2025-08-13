//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        System.out.println("Задание 1 и 2");
        int clientOs = 0;
        int clientDeviceYear = 2015;
        if (clientOs == 0 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения на IOS по ссылке.");
        } else if (clientOs == 0 && clientDeviceYear >= 2015){
            System.out.println("Установите версию приложения на IOS по ссылке");
        } else if (clientOs == 1 && clientDeviceYear < 2015){
            System.out.println("Установите облегченную версию приложения на Android по ссылке");
        } else if (clientOs == 1 && clientDeviceYear >= 2015){
            System.out.println("Установите версию приложения на Android по ссылке");
        }


        System.out.println("Задание 3");
        int year = 2021;
        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
            System.out.println(" Год является високосным.");
        } else {
            System.out.println("Год не является високосным.");
        }

        System.out.println("Задача 4");
        int deliveryDistance = 95;
        int deliveryDays = 1;
       if (deliveryDistance > 100){
           System.out.println("Доставки нет");
       } else if (deliveryDistance > 60){
           deliveryDays += 2;
           System.out.println("Потребуется дней " +deliveryDays +" на доставку");
       } else if (deliveryDistance > 20){
           deliveryDays +=1;
           System.out.println("Потребуется дней " +deliveryDays +" дней на доставку");
       }

        System.out.println("Задача 5");
        int monthNumber = 12;
        switch (monthNumber) {
            case 1:
                System.out.println("Январь (Зима)");
                break;
            case 2:
                System.out.println("Февраль (Зима)");
                break;
            case 3:
                System.out.println("Март (Весна)");
                break;
            case 4:
                System.out.println("Апрель (Весна)");
                break;
            case 5:
                System.out.println("Май (Весна)");
                break;
            case 6:
                System.out.println("Июнь (Лето)");
                break;
            case 7:
                System.out.println("Июль (Лето)");
                break;
            case 8:
                System.out.println("Август (Лето)");
                break;
            case 9:
                System.out.println("Сентябрь (Осень)");
                break;
            case 10:
                System.out.println("Октябрь (Осень)");
                break;
            case 11:
                System.out.println("Ноябрь (Осень)");
                break;
            case 12:
                System.out.println("Декабрь (Зима)");
                break;
            default:
                System.out.println("Такого месяца не существует");
        }
    }
}