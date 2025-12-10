import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        //Task 1
        int firstFriday = 7;
        for (; firstFriday <= 31; firstFriday++) {
            if (firstFriday % 7 == 0) {
                System.out.println("Сегодня пятница," + firstFriday + "-e число. Необходимо подготовить отчёт");
            }
        }
        //Task 2
        // first version app with 'do while'
        // Чётких правил не было по реализации 2-х версий в одном классе, решил оставить переменные,
        // что бы их не переиспользовать версию 2 закоментил.

        int marathonDistance = 42195;
        int distanceCovered = 0;
        do {
            if (distanceCovered % 500 == 0) {
                int remainingDistance = marathonDistance - distanceCovered;
                System.out.println("Держитесь! Осталось " + remainingDistance + " метров");
            }
            distanceCovered++;
        } while (distanceCovered <= marathonDistance);

        //Task 2
        // second version app with 'FOR'
        int changedMarathonDistance = 42195;
        int changedDistanceCovered = 0;
        for (; changedDistanceCovered <= changedMarathonDistance; changedDistanceCovered++) {
            if (changedDistanceCovered % 500 == 0) {
                int remainingDistance = changedMarathonDistance - changedDistanceCovered;
                System.out.println("Держитесь! Осталось " + remainingDistance + " метров");
            }
        }

        //Task 3
        //first version app with 'while'
        int daysForParking = 0;
        int driverBudget = 1000;
        int dailyParkingFee = 100;
        while (true) {
            if (daysForParking % 5 == 0 && daysForParking > 1) {
                daysForParking++;
                continue;
            }
            driverBudget -= dailyParkingFee;
            daysForParking++;
            if (driverBudget < dailyParkingFee) {
                System.out.println( daysForParking);
                break;
            }
        }
        //Task 3
//        second version app with 'FOR'
        for (; driverBudget != 0; daysForParking++) {
            if (daysForParking % 5 == 0) {
                continue;
            }
            driverBudget -= dailyParkingFee;
            if (driverBudget < dailyParkingFee) {
                System.out.println(daysForParking);
                break;
            }
        }

        //Task 4
        int monthOfInterestAccrual = 6;
        int interestRate = 7;
        int depositAmount = 15000;
        int plannedAmount = 12_000_000;
        int month = 0;
        int total = 0;
        while (true) {
            if (month % monthOfInterestAccrual == 0 && month > 1) {
                total = total + ((total * interestRate) / 100);
            }
            month++;
            total = total + depositAmount;
            System.out.println(month + " " + total);
            if (total >= plannedAmount) {
                break;
            }
        }

        //Task 5
        int charge = 60;
        int minute = 0;
        int overheats = 0;
        while (charge < 100) {
            minute++;
            if (minute % 10 == 0 && overheats <= 3) {
                overheats++;
                System.out.println("Перегрев");
                minute += 2;
                continue;
            }
            charge += 2;
            if (overheats == 3) {
                System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
                break;
            }
            if (charge == 100) {
                System.out.println("Время зарядки составило " + minute + " минут");
            }

        }

    }
}