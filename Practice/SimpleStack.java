package Practice;
import java.util.*;

interface IGenSimpleStack<T>{
    void push(T element) throws StackFullException;
    T pop() throws StackEmptyException;
}

class StackFullException extends Exception{
    public StackFullException() {
        super("Stack is full");
    }
}

class StackEmptyException extends Exception{
    public StackEmptyException() {
        super("Stack is empty");
    }
}

class GenSimpleStack<T> implements IGenSimpleStack<T>{
    Stack<T> stack= new Stack<>();

    public void push(T element) throws StackFullException{
        if(stack.size()==5){
            throw new StackFullException();
        }
        stack.push(element);
    }

    public T pop() throws StackEmptyException{
        if(stack.isEmpty()){
            throw new StackEmptyException();
        }
        return stack.pop();
    }
}



public class SimpleStack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GenSimpleStack<String> s=new GenSimpleStack<String>();
        int choice;
        while(true){
            choice=sc.nextInt();
            if(choice==1){
                String element=sc.next();
                try{
                    s.push(element);
                }catch(StackFullException e){
                    System.out.println("[Full-5] ");
                }
            }
            else if(choice==2){
                try{
                    System.out.println(s.pop());
                }catch(StackEmptyException e){
                    System.out.println("[Empty]");
                }
            }
            else if(choice==0){
                break;
            }
        }

        sc.close();
    }
}
