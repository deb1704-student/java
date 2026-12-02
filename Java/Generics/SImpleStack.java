
/* Import libraries */
import java.util.*;

/* Declare public class SimpleStack with main() method */
public class SimpleStack {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        GenSimpleStack<String> s = new GenSimpleStack<String>();

        int choice;

        while (true) {

            choice = sc.nextInt();

            if (choice == 1) {

                String element = sc.next();

                try {
                    s.push(element);
                } catch (StackFullException e) {
                    System.out.print("[Full-5] ");
                }
            }

            else if (choice == 2) {

                try {
                    System.out.print(s.pop() + " ");
                } catch (StackEmptyException e) {
                    System.out.print("[Empty]");
                }
            }

            else if (choice == 0) {
                break;
            }
        }

        sc.close();
    }
}

/* Declare interfce IGenSimpleStack<T> */
interface IGenSimpleStack<T> {

    void push(T element) throws StackFullException;

    T pop() throws StackEmptyException;
}

/* Declare GenSimpleStack<T> implementing interface IGenSimpleStack */
class GenSimpleStack<T> implements IGenSimpleStack<T> {

    Stack<T> stack = new Stack<T>();

    public void push(T element) throws StackFullException {

        if (stack.size() == 5) {
            throw new StackFullException();
        }

        stack.push(element);
    }

    public T pop() throws StackEmptyException {

        if (stack.empty()) {
            throw new StackEmptyException();
        }

        return stack.pop();
    }
}

/* Declare StackFullException class */
class StackFullException extends Exception {
    public StackFullException() {
        super("Stack is Full");
    }
}

/* Declare StackEmptyException class */
class StackEmptyException extends Exception {
    public StackEmptyException() {
        super("Stack is Empty");
    }
}
