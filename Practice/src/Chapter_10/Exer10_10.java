package Chapter_10;

import java.util.Arrays;

public class Exer10_10 {
    public static void main(String[] args) {
        Queue q = new Queue();
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        System.out.println(q.dequeue()); // Should be 1
        System.out.println(q.dequeue()); // Should be 2
        System.out.println(Arrays.toString(q.elements)); // Should shift elements

    }
}
class Queue{
    public static final int DEFAULT_CAPACITY = 8;
     int[] elements;
    private int size;

    Queue(){
        this.elements = new int[DEFAULT_CAPACITY];
        size = 0;
    }
    void enqueue(int v){
        if (size < elements.length){
            elements[size] = v;
        }
        else{
            int[] newArray = new int[elements.length * 2];
            for (int i = 0; i < elements.length; i++){
                newArray[i] = elements[i];
            }
            newArray[size] = v;
            this.elements = newArray;
        }
        size++;
    }

    int dequeue(){
        int firstElement = elements[0];
        elements = Arrays.copyOfRange(elements, 1, elements.length);
        size--;
        return firstElement;

    }
    boolean empty(){
        if (size == 0)
            return true;
        return false;
    }
    int getSize(){
        return size;
    }
}
