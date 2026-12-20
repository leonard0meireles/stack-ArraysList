package model.util;

import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.List;

public class Stack<T> {
    private List<T> list;

    public Stack() {
        this.list = new ArrayList<T>();
    }

    public void push(T item) {
        this.list.add(item);
    }

    public T pop() {
        if (this.isEmpty()) {
            throw new EmptyStackException();
        }
        return this.list.remove(this.list.size() - 1);
    }

    public T peek() {
        if (this.isEmpty()) {
            throw new EmptyStackException();
        }
        return this.list.get(this.list.size() - 1);
    }

    public boolean isEmpty() {
        return this.list.isEmpty();
    }

    public int count() {
        return this.list.size();
    }

    public void clear(){
        this.setList(new ArrayList<>());
    }

    public List<T> getList() {
        return list;
    }

    private void setList(List<T> list) {
        this.list = list;
    }

}
