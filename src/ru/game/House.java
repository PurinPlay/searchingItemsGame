package ru.game;

import java.util.ArrayList;
import java.util.List;

public class House {
    private Room exit;
    private Room current;
    private List <Room> rooms;
    public House(){
        Room livingRoom = new Room("Гостинная");
        livingRoom.setDescription("Вы попали в гостинную. Тут убрано");
        Room closet = new Room("Чулан");
        closet.setDescription("Вы попали в чулан. Кажется выхода нет...");
        Room kitchen = new Room("Кухня");
        kitchen.setDescription("Вы попали в кухню. Тут вкусно пахнет");
        Room sleepingRoom = new Room("Спальня");
        sleepingRoom.setDescription("Вы попали в спальню. Какой же тут бардак!");
        Room toilet = new Room("Туалет");
        toilet.setDescription("Вы попали в туалет! Фу, как же тут воняет");
        Room veranda = new Room("Веранда");
        veranda.setDescription("Вы попали на веранду. Тут так красиво :)");
        Room exit = new Room("Покинуть хату (завершает работу)");

        rooms = new ArrayList<>();
        rooms.add(livingRoom);
        rooms.add(closet);
        rooms.add(kitchen);
        rooms.add(sleepingRoom);
        rooms.add(toilet);
        rooms.add(veranda);

        livingRoom.link(closet, true);
        livingRoom.link(kitchen);
        livingRoom.link(sleepingRoom);
        livingRoom.link(veranda);

        sleepingRoom.link(toilet);

        toilet.link(veranda);

        livingRoom.link(exit);
        veranda.link(exit);
        toilet.link(exit);

        current = livingRoom;
    }
    public void move(Room room){
        current = room;
    }
    public void nearRooms(){
        Room[] rooms = current.getRoomList();
        for(int i = 0; i < rooms.length; i++){
            System.out.println(i+1 + ". " + rooms[i].getTitle());
        }
    }
    public Room getRoom(int number){
        try {
            return current.getRoomList()[number];
        }catch (Exception e){
            System.out.println("Такой комнаты нет :(");
            return current;
        }
    }

    public Room getExit() {
        return exit;
    }

    public Room getCurrent() {
        return current;
    }
}
