package model.util;

import java.util.ArrayList;
import java.util.List;

public class Stack<T> {
    private List<T> list;

    public Stack(){
        this.list = new ArrayList<T>();
    }

    public void push(T item){
        this.list.add(item);
    }

    public boolean isEmpty(){
        return this.list.isEmpty();
    }

    public List<T> getList() {
        return list;
    }

    private void setList(List<T> list) {
        this.list = list;
    }

    
}
