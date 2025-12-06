import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

    // Task 1
        System.out.println("==TASK 1 and TASK 2==");
        int clientOS = 1;
        boolean iOS = (clientOS == 0);
        boolean android = (clientOS == 1);
    // Task 2
        int clientDeviceYear = 2015;

        if (clientDeviceYear < 2015 && iOS){
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else
            if (clientDeviceYear < 2015 && android) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        }else
            if (clientDeviceYear >= 2015 && iOS){
            System.out.println("Установите версию приложения для iOS по ссылке");
        }else
            if (clientDeviceYear >= 2015 && android){
            System.out.println("Установите версию приложения для Android по ссылке");
        }else{
            System.out.println("Ваша устройство не поддерживает наше приложение. Используйте устройства с операционными системами iOS или Android ");
        }
    //Task 3
        System.out.println("==TASK 3==");
            int year = 2021;
            int beginningOfTheLeapYear = 1584;
            int resultYears = year - beginningOfTheLeapYear; // Добавил переменную, что бы меньше писать.
            if (resultYears % 4 == 0 && resultYears % 100 != 0){
                System.out.println("Год високосный!" );
                System.out.println("Почему так: С начала отсчёта "
                        + beginningOfTheLeapYear + " года, прошло "
                        + resultYears + " года(лет). Следовательно "
                        + resultYears + " % 4 = 0, но не делится без остатка на 100.");
            }else
                if (resultYears % 400 == 0){
                System.out.println("Год високосный.");
                    System.out.println("Почему так: С начала отсчёта "
                            + beginningOfTheLeapYear + " года, прошло "
                            + resultYears + " года(лет). Следовательно "
                            + resultYears + " % 400 = 0.");
            }else
                if (resultYears % 100 == 0){
                System.out.println("Год не високосный.");
                    System.out.println("Почему так: С начала отсчёта "
                            + beginningOfTheLeapYear + " года, прошло "
                            + resultYears + " года(лет). Следовательно "
                            + resultYears + " % 100 = 0.");
            } else {
                System.out.println("Год не високосный.");
                    System.out.println("Почему так: С начала отсчёта "
                            + beginningOfTheLeapYear + " года, прошло "
                            + resultYears + " года(лет). Следовательно "
                            + resultYears + " % 4 не делится без остатка, так же "
                            + resultYears + " % 400 не делиться без остатка.");
            }
    //Task 4
        System.out.println("==TASK 4==");
        int deliveryDistance = 95;
        int countDays = 1;
        if (deliveryDistance < 20){
            System.out.println("Потребуется дней: " + countDays + " срок доставки.");
        }else
            if (deliveryDistance >= 20 && deliveryDistance < 60){
            System.out.println("Потребуется дней: " + (countDays + 1) + " срок доставки.");
        }else
            if (deliveryDistance >= 60 && deliveryDistance < 100){
            System.out.println("Потребуется дней: " + (countDays + 2) + " срок доставки.");
        }else {
            System.out.println("Доставки нет");
        }
    //TASK 5
        System.out.println("==TASK 5==");
        int monthNumber = 12;
        switch (monthNumber){
            case 12:
            case 1:
            case 2:
                System.out.println("Зима");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println("Весна");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println("Лето");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println("Осень");
                break;
            default:
                System.out.println("Номер месяца больше 12");
        }
    }
}