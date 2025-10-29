package com.xworkz.building.internal;

public class Floor {

    public String floorName;
    public int roomNumber;
    public Rooms[] room;

    public Floor(String floorName, int roomNumber, Rooms[] rooms) {
        this.floorName = floorName;
        this.roomNumber = roomNumber;
        this.room = rooms;
    }

    public void displayFloor() {
        System.out.println("Floor name: " + floorName);
        System.out.println("Room number: " + roomNumber);
        System.out.println("Room Details: " + room);

        displayRooms();
    }

    public void displayRooms() {
        for (Rooms room : room) {
            room.displayRoom();
        }
    }
}