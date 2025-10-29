package com.xworkz.building.external;

import com.xworkz.building.internal.Buildings;
import com.xworkz.building.internal.Floor;
import com.xworkz.building.internal.Rooms;

public class BuildingRunner {
    public static void main(String[] args) {

        Buildings building = new Buildings();

        Rooms[] roomsFloor1 = {new Rooms("fan", "light", "fridge", "mic")};
        Rooms[] roomsFloor2 = {new Rooms("light", "bed", "bulb", "speaker")};
        Rooms[] roomsFloor3 = {new Rooms("mixi", "glass", "switch", "belt")};
        Rooms[] roomsFloor4 = {new Rooms("door", "plate", "bedsheet", "food")};
        Rooms[] roomsFloor5 = {new Rooms("window", "sofa", "oil", "fruits")};
        Rooms[] roomsFloor6 = {new Rooms("bed", "toy", "gas", "bike")};
        Rooms[] roomsFloor7 = {new Rooms("mic", "comb", "liquid", "car")};

        Floor firstFloor = new Floor("qqf", 101, roomsFloor1);
        Floor secondFloor = new Floor("wwf", 102, roomsFloor2);
        Floor thirdFloor = new Floor("eef", 103, roomsFloor3);
        Floor fourthFloor = new Floor("rrf", 104, roomsFloor4);
        Floor fifthFloor = new Floor("ttf", 105, roomsFloor5);
        Floor sixthFloor = new Floor("yyf", 106, roomsFloor6);
        Floor seventhFloor = new Floor("uuf", 107, roomsFloor7);

        Floor[] floors = {firstFloor, secondFloor, thirdFloor, fourthFloor, fifthFloor, sixthFloor, seventhFloor};

        building.displayBuilding(floors);
    }
}
