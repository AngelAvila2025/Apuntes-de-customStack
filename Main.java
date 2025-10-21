public class Main {
    public static void main(String[] args) {
        ArrayStack<Integer> myStack = new ArrayStack<>();

        myStack.push(1);
        myStack.push(2);
        myStack.push(3);
        myStack.push(4);

        System.out.println("Pila actual:");
        myStack.printStack();

        myStack.pop();

        System.out.println("Después de hacer pop:");
        myStack.printStack();

        System.out.println("Elemento en la cima (peek): " + myStack.peek());
    }
}
