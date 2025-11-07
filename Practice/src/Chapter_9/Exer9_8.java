package Chapter_9;

public class Exer9_8 {
    public static void main(String[] args) {
        Fan object1 = new Fan();
        Fan object2 = new Fan();
        object1.setSpeed(Fan.FAST);
        object1.setRadius(10);
        object1.setColor("yellow");
        object1.setStatus(true);
        object2.setSpeed(Fan.MEDIUM);
        object2.setRadius(5);
        object2.setColor("blue");
        object2.setStatus(false);
        System.out.println(object1.toString());
        System.out.println(object2.toString());
    }
}
class Fan{
    public static final int SLOW = 1;
    public static final int MEDIUM = 2;
    public static final int FAST = 3;
    private int speed;
    private boolean on;
    private double radius;
    String color;
    Fan(){
        this.speed = SLOW;
        this.on = false;
        this.radius = 5;
        this.color = "blue";
    }
    int getSpeed(){
        return this.speed;
    }
    boolean getStatus(){
        return this.on;
    }
    double getRadius(){
        return this.radius;
    }
    String getColor(){
        return this.color;
    }
    void setSpeed(int speed){
        this.speed = speed;
    }
    void setStatus(boolean on){
        this.on = on;
    }
    void setRadius(double radius){
        this.radius = radius;
    }
    void setColor(String color){
        this.color = color;
    }
    public String toString(){
        String s = "";
        if (this.on){
            s = "Fan's speed is "+this.speed+". Fan's color is "+this.color+". Fan has a radius of "+this.radius+".";
        }
        else
            s = "Fan is off. Fan is of color "+this.color+" and its radius is "+this.radius;
        return s;

    }
}
