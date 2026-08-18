import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {

        System.out.println("Задача №1");


        int firstFridey = 5;
        for (int a = 1; a <= 31; a++) {
            if ((a - firstFridey) % 7 == 0) {
                System.out.println(" сегодня пятница " + a + "(е)" + " число необходимо подготовить отчет ");
            }
        }


        System.out.println("Задача №2 способ 1");


        int totalDistance = 42195;
        int myDistance = 500;
        int distanceTraveled = 0;
        do {
            System.out.println(" Держитесь! Осталось " + totalDistance + " метров ");
            totalDistance = totalDistance - myDistance;
            distanceTraveled = distanceTraveled + myDistance;
        } while (totalDistance > 0);

        System.out.println(" способ 2");

        int distance = 0;
        int fullDistance = 42195;
        for (; distance < fullDistance; distance += 500) {
            System.out.println("Держитесь! Осталось " + (fullDistance - distance) + " метров");
        }


        System.out.println("Задача №3");

        int day = 0;
        int budget = 500;
        while (budget >= 100) {
            day++;
            if (day % 5 != 0) {
                budget -= 100;

            }
        }
        System.out.println(day + " дней ");

        day = 0;
        budget = 500;
        while (budget >= 100) {
            day++;
            if (day % 5 == 0) {
                continue;


            }
            budget -= 100;
        }

        System.out.println(day + " дней ");
        budget = 500;

        for (day = 1; ; day++) {
            if (day % 5 == 0) {
                continue;

            }
            budget -= 100;
            if (budget < 100) {
                break;
            }


        }
        System.out.println(day);

        System.out.println("Задача №4");
        int month = 0;
        int total = 0;
        int bonusMoney = 15000;
        while (true) {
            month++;
            if (month % 6 == 0) {
                total = total + total / 100 * 7;
            }
            total = total + bonusMoney;
            if (total >= 12000000) {
                break;
            }
            System.out.println(" Месяц " + month + " накоплений " + total);
        }
        System.out.println(" цель достигнута! понадобилось " + month + " месяца ");


        System.out.println("Задача №5");


        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge < 100 && overheats <= 3) {
            minute++;
            charge = charge + 2;
            if (minute % 10 == 0) {
                overheats++;
                continue;
            }
            if (overheats == 3) {
                System.out.println("Зарядка прекращена. Текущий заряд " + charge);
                break;
            }
        }
        System.out.println("Время зарядки составило " + minute + " мин ");
    }
}






