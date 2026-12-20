package model.util;

import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.List;

/**
 * Stack implemented by the {@code author} to study and understand Data
 * Structures.
 * 
 * @param <T> the type of the elements
 * @author Leonardo
 * @since 12-20-2026
 */
public class Stack<T> {
    private List<T> list;

    public Stack() {
        this.list = new ArrayList<T>();
    }

    /**
     * To stack the {@code item} on the Stack.
     * 
     * @param item to be stack
     */
    public void push(T item) {
        this.list.add(item);
    }

    /**
     * Unstack the first item from the stack, otherwise, the item at the {@code top}
     * and return it. Throws {@code EmptyStackException} if stack is empty.
     * 
     * @return T item unstacked from the {@code top}
     * @throws EmptyStackException if the stack is empty
     */
    public T pop() {
        if (this.isEmpty()) {
            throw new EmptyStackException();
        }
        return this.list.remove(this.list.size() - 1);
    }

    /**
     * Returns the first element of the stack, otherwise, at the {@code top} of the
     * stack without unstacking it. Throws {@code EmptyStackException} if stack is
     * empty.
     * 
     * @return T item at the {@code top}
     * @throws EmptyStackException if the stack is empty
     */
    public T peek() {
        if (this.isEmpty()) {
            throw new EmptyStackException();
        }
        return this.list.get(this.list.size() - 1);
    }

    /**
     * Returns if the stack is empty.
     * 
     * @return if the stack is empty
     */
    public boolean isEmpty() {
        return this.list.isEmpty();
    }

    /**
     * Returns the number of {@code items} does the stack contains.
     * 
     * @return the number of {@code items} does the stack contains
     */
    public int count() {
        return this.list.size();
    }
    /**
     * Remove all the elements of the stack. The stack will be empty after this call returns. 
     */
    public void clear(){
        this.setList(new ArrayList<>());
    }

    private List<T> getList() {
        return list;
    }

    private void setList(List<T> list) {
        this.list = list;
    }

}
