//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int age = 20;

        if (age >= 18) {
            System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний");
        } else {
            System.out.println("Если возраст человека равен " + age + ", то он не достиг совершеннолетия, нужно немного подождать");
        }
        int degree = 7;
        if (degree <=5) {
            System.out.println("На улице" + degree + " градусов, нужно надеть шапку");
        } else {
            System.out.println("Можно идти без шапки");
        }
        int kmPerHour = 70;
        if (kmPerHour > 60 ) {
            System.out.println("Если сокорость " + kmPerHour + ", то придеться заплатить за штраф");
        } else {
            if (kmPerHour <= 60) {
                System.out.println("Если скорость " + kmPerHour + ", то можно ездить спокойно");
            }
        }
        int age1 = 10;

        if (age1 >= 2 && age1 <= 6) {
            System.out.println("Если возраст человека равен " + age1 + ", то ему нужно ходить в детский сад");
        } else {
            if (age1 >= 7 && age1 <= 17) {
                System.out.println("Если возраст человека равен " + age1 + ", то ему нужно ходить в школу");
            } else {
                if (age1 >= 18 && age1 <= 24) {
                    System.out.println("Если возраст человека равен " + age1 + ", то ему нужно ходить в университет");
                } else {
                    if (age1 > 24) {
                        System.out.println("Если возраст человека равен " + age1 + ", то ему пора ходить на работу");
                    }
                }
            }
        }
        int age3 = 10;
        boolean hasAdult = true;

        if (age3 < 5) {
            System.out.println("Если возраст ребенка равен " + age3 + ", то ему нельзя кататься на аттракционе");
        }

        if (age3 >= 5 && age3 <= 14 && hasAdult) {
            System.out.println("Если возраст ребенка равен " + age3 + ", то ему можно кататься на аттракционе в сопровождении взрослого");
        }

        if (age3 >= 5 && age3 <= 14 && !hasAdult) {
            System.out.println("Если возраст ребенка равен " + age3 + ", то ему нельзя кататься на аттракционе без сопровождения взрослого");
        }

        if (age3 > 14) {
            System.out.println("Если возраст ребенка равен " + age3 + ", то ему можно кататься на аттракционе без сопровождения взрослого");
        }
        int passenger = 71;
        if (passenger < 60) {
            System.out.println("Есть сидячие места");
        }
        if (passenger < 102) {
            System.out.println("Есть только стоячие места");
        } else {
            System.out.println("Мест нет");
        }
        int one = 11;
        int two = 23;
        int three = 14;

        if (one >= two && one >= three) {
            System.out.println("Наибольшее число: " + one);
        }
        if (two >= one && two >= three) {
                System.out.println("Наибольшее число: " + two);
            } else {
                System.out.println("Наибольшее число: " + three);
            }
        }
        }