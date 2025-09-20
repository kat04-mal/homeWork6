//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Задача 1
        System.out.println("\nЗадача 1");
        for(int i = 1; i <= 10; i++){
            System.out.println(i);
        }

        //Задача 2
        System.out.println("\nЗадача 2");
        for(int i = 10; i >= 1; i--){
            System.out.println(i);
        }

        //Задача 3
        System.out.println("\nЗадача 3");
        for(int i = 0; i <= 17; i+=2){
            System.out.println(i);
        }

        //Задача 4
        System.out.println("\nЗадача 4");
        for(int i = 10; i >= -10; i--){
            System.out.println(i);
        }

        //Задача 5
        System.out.println("\nЗадача 5");
        for (int year = 1904; year <= 2096; year+=4){
            System.out.println(year + "  год является високосным");
        }

        //Задача 6
        System.out.println("\nЗадача 6");
        for(int i = 7; i <=98; i+=7){
            System.out.println(i);
        }

        //Задача 7
        System.out.println("\nЗадача 7");
        for(int i = 1; i <= 512; i=i*2){
            System.out.println(i);
        }

        //Задача 8
        System.out.println("\nЗадача 8");
        int saving = 29000;
        double totalSaving = 0;
        for (int i = 1; i <= 12; i++){
            totalSaving = totalSaving + saving;
            System.out.println("Месяц " + i + ",сумма накоплений равна " + totalSaving + " рублей");
        }

        //Задача 9
        int savings = 29000;
        totalSaving = 0;
        System.out.println("\nЗадача 9");
        for (int i = 1; i <= 12; i++){
            totalSaving = totalSaving * 1.01;
            totalSaving += savings;
            System.out.println("Месяц " + i + ",сумма накоплений равна " + totalSaving + " рублей");
        }

        //Задача 10
        System.out.println("\nЗадача 10");
        for (int i = 1; i <= 10; i++){
            System.out.println("2 * " + i + " = " + i * 2);
        }
    }
}