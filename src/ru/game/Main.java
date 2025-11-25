package ru.game;

import java.util.Scanner;

public class Main {
    static House game;
    static Scanner sc;
    public static void actionList(){
        System.out.println(
            "======================================================\n" +
            "1. Переместиться\n" +
            "2. Осмотреться (показывает описание доступные комнаты)\n" +
            "3. Обыскать (ищет предметы в комнате)\n" +
            "4. TBA\n" +
            "======================================================"
        );
    }
    public static void move(){
        System.out.print("Введите номер комнаты.\n>");
        game.move(game.getRoom(sc.nextInt()-1));
    }
    public static void action(int number){
        switch (number){
            case 1:
                move();
                break;
            case 2:
                game.nearRooms();
                break;
            case 3:
            case 4:
                System.out.println("TBA");
                break;
            default:
                System.out.println("Действия с таким номером нет :(");
        }
    }
    public static void main(String[] args) {
        game = new House();
        sc = new Scanner(System.in);
        while (game.getCurrent() != game.getExit()){
            System.out.println(game.getCurrent().getDescription());
            actionList();
            System.out.print("Выберите действие.\n> ");
            int actionNumber = sc.nextInt();
            System.out.println("======================================================");
            action(actionNumber);
            System.out.println("======================================================");
        }
    }
}