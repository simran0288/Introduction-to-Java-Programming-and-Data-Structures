package Chapter_10;

import java.util.Scanner;

public class Exer10_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a positive number: ");
        int num = sc.nextInt();
        StackOfIntegers factors = new StackOfIntegers();
        int quotient = num;
        int i  = 2;
        while (quotient != 1){
            if (quotient % i == 0){
                factors.push(i);
                quotient = quotient / i;
                i = 2;}
            else
                i++;
        }
        for (int j = factors.getSize() - 1; j >= 0; j--){
            System.out.print(factors.pop()+" ");
        }
    }
}
class StackOfIntegers {
    private int[] elements;
    private int size;
    public static final int DEFAULT_CAPACITY = 16;

    /** Construct a stack with the default capacity (16) */
    public StackOfIntegers() {
        this(DEFAULT_CAPACITY);
    }

    /** Construct a stack with the specified capacity */
    public StackOfIntegers(int capacity) {
        elements = new int[capacity];
    }

    /** Push a new integer to the top of the stack */
    public void push(int value) {
        if (size >= elements.length) {
            int[] temp = new int[elements.length * 2]; // Double the array size
            System.arraycopy(elements, 0, temp, 0, elements.length);
            elements = temp;
        }
        elements[size++] = value;
    }

    /** Pop an element from the top of the stack */
    public int pop() {
        return elements[--size];
    }

    /** Return the top element from the stack without removing it */
    public int peek() {
        return elements[size - 1];
    }

    /** Test whether the stack is empty */
    public boolean empty() {
        return size == 0;
    }

    /** Return the number of elements in the stack */
    public int getSize() {
        return size;
    }
}

