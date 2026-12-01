/*public class GenericDemo<T> {
    T data[] = (T[]) new Object[3];
    public static void main(String[] args){
        GenericDemo<Integer> integerGenericDemo = new GenericDemo<>();
        integerGenericDemo.data[0] = 1;
        integerGenericDemo.data[1] = 2;
        integerGenericDemo.data[2] = 3;

        for (int i = 0; i < integerGenericDemo.data.length; i++) {
            System.out.println(integerGenericDemo.data[i]);
        }

        GenericDemo<String> stringGenericDemo = new GenericDemo<>();
        stringGenericDemo.data[0] = "Hello";
        stringGenericDemo.data[1] = "World";
        stringGenericDemo.data[2] = "!";

        for (int i = 0; i < stringGenericDemo.data.length; i++) {
            System.out.println(stringGenericDemo.data[i]);
        }
    }
}*/

@SuppressWarnings ("unchecked")
class MyArray<T> {
    T A[] = (T[]) new Object[10];
    int length = 0;
    public void append(T value) {
        A[length++] = value;
    }
    public void display() {
        for (int i = 0; i < length; i++) {
            System.out.println(A[i]);
        }
    }
}

public class GenericDemo{

    public static void main(String[] args) {
        MyArray<Integer> integerMyArray = new MyArray<>();
        integerMyArray.append(1);
        integerMyArray.append(2);
        integerMyArray.append(3);
        integerMyArray.display();

        MyArray<String> stringMyArray = new MyArray<>();
        stringMyArray.append("Hello");
        stringMyArray.append("World");
        stringMyArray.append("!");
        stringMyArray.display();
    }
}
