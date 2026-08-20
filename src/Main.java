public class Main {
    public static void main(String[] args) {

        System.out.println("Задача №1");


        int firstFriday = 2;
        int currentDay = 1;
        for (; currentDay <= 31; currentDay++) {
            if ((currentDay - firstFriday) % 7 == 0) {
                System.out.println(" сегодня пятница, " + currentDay + "-е число. Необходимо подготовить отчет ");
            }
        }


        System.out.println(" Задача №2 способ 1");
        int totalDistance = 42195;
        int myDistance = 0;
        do {
            System.out.println(" Держитесь! Осталось " + (totalDistance - myDistance) + " метров ");
            myDistance += 500;
        } while (myDistance < totalDistance);


        System.out.println(" способ 2 ");

        myDistance = 0;
        totalDistance = 42195;
        for (; myDistance < totalDistance; myDistance += 500) {
            System.out.println(" Держитесь! Осталось " + (totalDistance - myDistance) + " метров ");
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
        while (total < 12_000_000) {
            total += 15000;
            month++;
            if (month % 6 == 0) {
                total *= 1.07;
            }
            System.out.println("Месяц " + month + " Сумма " + total);
            if (total >= 12_000_000) {
                break;
            }
        }
        System.out.println(" цель достигнута!!! ");


        System.out.println("Задача №5");

        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge < 100 && overheats <= 3) {
            minute++;
            charge = charge + 2;
            if (minute % 10 == 0) {
                overheats++;

                System.out.println(overheats);
                System.out.println(" Заряд " + charge + " % ");
                if (overheats == 3) {
                    break;
                }
                continue;
            }
            System.out.println(" Текущий заряд " + charge + " % ");
        }
    }




}







