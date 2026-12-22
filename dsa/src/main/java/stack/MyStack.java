package stack;

import java.util.NoSuchElementException;

//Implement Stack using LinkedList
public class MyStack<T> {
    private Node<T> top;
    private int size;

    public void push(T value) {
        Node<T> newNode = new Node<T>(value);
        newNode.setNext(top);
        top = newNode;
        size++;
    }

    public T pop() {
        if(top==null){
            throw new NoSuchElementException("Stack is empty");
        }
        else{
            Node<T> pop = top;
            top = top.getNext();
            size--;
            return pop.getData();
        }
    }

    public T peek() {
        if(top==null){
            throw new NoSuchElementException("Stack is empty!");
        }
        else{
            return top.getData();
        }
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size==0;
    }
    //just for internal testing purpose.
    private void display() {
        Node<T> temp = top;
        while(temp!=null){
            System.out.print(temp.getData()+" ");
            temp = temp.getNext();
        }
        System.out.println();
    }
}
