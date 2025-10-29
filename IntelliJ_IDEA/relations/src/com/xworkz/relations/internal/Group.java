package com.xworkz.relations.internal;

public class Group {
    private String groupName;

    public Group(String groupName) {
        this.groupName = groupName;
    }

    public void displayGroup() {
        System.out.println("Corporate Group: " + groupName);
    }
}

