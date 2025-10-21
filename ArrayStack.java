import java.util.Arrays;

public class ArrayStack<T> implements MyStack<T> {

    private Object[] data;
    private int top;

    public ArrayStack() {
        this(10);
    }

    public ArrayStack(int initialCapacity) {
        this.data = new Object[initialCapacity];
        this.top = 0;
    }

    @Override
    public void push(T value) {
        addCapacity();
        this.data[top++] = value;
    }

    @SuppressWarnings("unchecked")
    @Override
    public T pop() {
        if (isEmpty()) {
            System.out.println("No hay elementos en el stack");
            return null;
        }
        T value = (T) data[--top];
        data[top] = null;
        return value;
    }

    @SuppressWarnings("unchecked")
    @Override
    public T peek() {
        if (isEmpty()) {
            System.out.println("No hay elementos en el stack");
            return null;
        }
        return (T) data[top - 1];
    }

    @Override
    public boolean isEmpty() {
        return top == 0;
    }

    @Override
    public int size() {
        return top;
    }

    @Override
    public void clear() {
        Arrays.fill(data, 0, top, null);
        top = 0;
    }

    @Override
    public void printStack() {
        if (isEmpty()) {
            System.out.println("El stack está vacío.");
            return;
        }
        System.out.println("Elementos en el stack:");
        for (int i = top - 1; i >= 0; i--) {
            System.out.println(data[i]);
        }
    }

    private void addCapacity() {
        if (top == data.length) {
            int newCap = data.length * 2;
            data = Arrays.copyOf(data, newCap);
        }
    }
}