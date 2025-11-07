package com.example.practice2;

public class Flower1{
    public static void main(String[] args) {
        System.out.println("How many flowers you want to enter?");

        //while ()
    }
}

abstract class Flower {
    private String name;
    private String color;

    public String getColor() {
        return color;
    }

    public String getName() {
        return name;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setName(String name) {
        this.name = name;
    }
    public abstract void fragrance();

    public void bloom(){
        System.out.println("The flower is blooming.");
    }

    @Override
    public String toString() {
        return "Name='" + name + ", color='" + color + '}';
    }
}
class Rose extends Flower{
    @Override
    public void fragrance(){
        System.out.println("Sweet and romantic fragrance.");
    }
}

class Sunflower extends Flower{
    @Override
    public void fragrance() {
        System.out.println("Fresh and earth fragrance");
    }
}
