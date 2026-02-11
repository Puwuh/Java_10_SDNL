package Minggu_10;
import java.util.LinkedList;

public class Queue {
    private LinkedList<Integer> list;
    
    public Queue() {
        list = new LinkedList<>();
    }
    
    public void enqueue(int value) {
        list.addLast(value);
    }
    
    public int dequeue() {
        return list.removeFirst();
    }
    
    public boolean isEmpty() {
        return list.isEmpty();
    }
}