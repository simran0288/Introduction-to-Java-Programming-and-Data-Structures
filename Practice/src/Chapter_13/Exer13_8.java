package Chapter_13;
import java.util.ArrayList;
import java.util.Arrays;


public class Exer13_8 {
    public static void main(String[] args) {
        ArrayList<Object> list1 = new ArrayList<>();
        list1.add("Element 1");
        list1.add("E2");
        list1.add("Element 2");
        list1.add("E2");
        MyStack stack1 = new MyStack();
        stack1.setList(list1);


        // Perform deep copy
        MyStack stack2 = (MyStack) stack1.clone();

        list1.add("hi");
        System.out.println(stack1.compareTo(stack2));

        // Modify the copied stack
        stack2.pop();

        // Print both stacks
        System.out.println("Original stack: " + stack1.getList());
        System.out.println("Copied stack: " + stack2.getList());
    }
}

class MyStack implements Cloneable{
    private ArrayList<Object> list = new ArrayList<>();

    public void setList(ArrayList<Object> list) {
        this.list = list;
    }

    // Check if the stack is empty
    public boolean isEmpty() {
        return list.isEmpty();
    }

    // Get the size of the stack
    public int getSize() {
        return list.size();
    }

    // Pop an object from the stack
    public Object pop() {
        Object o = list.get(getSize() - 1);
        list.remove(getSize() - 1);
        return o;
    }

    // Peek the top object from the stack
    public Object peek() {
        return list.get(getSize() - 1);
    }

    // Push an object to the stack
    public void push(Object o) {
        list.add(o);
    }

    // To display the stack content
    public String toString() {
        return "stack: " + list.toString();
    }

    public Object clone() {
        try {
            MyStack stackClone = (MyStack) super.clone();
            stackClone.list = (ArrayList<Object>) (list.clone());
            return stackClone;
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    public ArrayList<Object> getList() {
        return list;
    }

    public int compareTo(MyStack stack2) {
        if (this.list.equals(stack2.list))
            return 0;
        if (this.list.size() > stack2.list.size())
            return 1;
        return -1;
    }
}
