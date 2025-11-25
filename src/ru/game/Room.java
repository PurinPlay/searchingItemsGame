package ru.game;

import java.util.ArrayList;
import java.util.List;

public class Room {
    private List<Room> connections;
    private String title;
    private String description;
    private Items item;
    public Room(String title){
        this.title = title;
        description = "";
        connections = new ArrayList<>();
    }

    public void link(Room room){
        link(room, false);
    }

    public void link(Room room, boolean oneWay){
        connections.add(room);
        if(!oneWay){
            room.linkBack(this);
        }
    }

    public void linkBack(Room room){
        connections.add(room);
    }

    public Room[] getRoomList(){
        Room[] out = new Room[connections.size()];
        for(int i = 0; i < connections.size(); i++){
            out[i] = connections.get(i);
        }
        return out;
    }

    public Items getItem() {
        return item;
    }

    public void setItem(Items item) {
        this.item = item;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}