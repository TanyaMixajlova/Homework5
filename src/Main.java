//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите цифру в зависимости от вашей ОС,0 — iOS, 1 — Android");
        int clientOS = scanner.nextInt();
        if (clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else {
            System.out.println("Установите версию приложения для Android по ссылке");
        }
        System.out.println("Задача 2");
        System.out.println("Введите цифру в зависимости от вашей ОС,0 — iOS, 1 — Android");
        int clientOS2 = scanner.nextInt();
        System.out.println("Введите год создания вашего телефона");
        int clientDeviceYear = scanner.nextInt();
        if (clientOS2 == 0 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientOS2 == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS2 == 1 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else {
            System.out.println("Установите версию приложения для Android по ссылке");
        }
        System.out.println("Задача 3");
        System.out.println("Введите год");
        int year = scanner.nextInt();
        if (year < 1584) {
            System.out.println("Год не является высокосным");
        } else if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
            System.out.println("Год высокосный");
        } else {
            System.out.println("Год не высокосный");
        }
        System.out.println("Задача 4");
        System.out.println("Введите расстояние от офиса до адреса доставки");
        int distance = scanner.nextInt();
        int deliveryDays = 1;
        if (distance < 20) {
            System.out.println("Потребуется дней:" + deliveryDays);
        } else if (distance < 60) {
            deliveryDays += 1;
            System.out.println("Потребуется дней:" + deliveryDays);
        } else if (distance < 100) {
            deliveryDays += 2;
            System.out.println("Потребуется дней:" + deliveryDays);
        } else {
            System.out.println("Доставка не осуществляется");
        }
        System.out.println("Задача 4 с инициализацией переменной 95");
        int deliveryDistance = 95;
        int deliveryDays2 = 1;
        if (distance < 20) {
            System.out.println("Потребуется дней:" + deliveryDays2);
        } else if (distance < 60) {
            deliveryDays2 += 1;
            System.out.println("Потребуется дней:" + deliveryDays2);
        } else if (distance < 100) {
            deliveryDays2 += 2;
            System.out.println("Потребуется дней:" + deliveryDays2);
        } else {
            System.out.println("Доставка не осуществляется");
        }
        System.out.println("Задача 5");
        System.out.println("Введите месяц времени года");
        int seasonOfTheYear = scanner.nextInt();
        switch (seasonOfTheYear) {
            case 1, 2, 12:
                System.out.println("Зима");
                break;
            case 3, 4, 5:
                System.out.println("Весна");
                break;
            case 6, 7, 8:
                System.out.println("Лето");
                break;
            case 9, 10, 11:
                System.out.println("Осень");
                break;
            default:
                System.out.println("Такого сезона года не существует");
        }
        scanner.close();
    }
}