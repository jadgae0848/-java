package com.xworkz.fruits.internal;

public class Apple extends Fruits {

    public String fruitColor;
    public int price;

    public Apple(String fruitName,int price){

        this.fruitColor=fruitColor;
        this.price=price;
    }

    public void showFruits(){

        System.out.println("the fruitColor is="+fruitColor);
    }
    public void showFruitPrice(){
        System.out.println("the fruits price is ="+price);

    }



}
