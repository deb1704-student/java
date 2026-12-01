@FunctionalInterface // This is a functional interface with a single abstract method
interface MyLambda {
    void display(); // Abstract method
}

interface MyAdd {
    int add(int a, int b);
}

/*
 * class My implements MyLambda{
 * public void display(){
 * System.out.println("Hello World");
 * }
 * }
 */
class UseLambda {
    public void callLambda(MyLambda ml) {
        ml.display();
    }
}

class Demo {
    int d = 0; // instance variable

    public void method1() {
        // int c =0; // local variable
        MyLambda m1 = () -> {
            // int count =0;
            System.out.println("Hello World");
            System.out.println("Count: " + /* count */ /* c */ d);
        };

        m1.display();
    }

    public void method2() {
        UseLambda ul = new UseLambda();
        ul.callLambda(() -> {
            System.out.println("Hello");
        });
    }
}

public class MyLambda1 {
    public static void main(String[] args) {

        // My m = new My();
        // MyLambda m = new My();
        /*
         * MyLambda m1 = () -> {
         * System.out.println("Hello World");
         * }; // Lambda expression
         * m1.display();
         * MyAdd m2 = (a, b) -> a + b; // Lambda expression for addition
         * System.out.println("Addition: " + m2.add(10, 20));
         */

        Demo d = new Demo();
        d.method1();
        d.method2();
    }
}

/*
 * Lambda expressions are a feature in Java that allow you to create instances
 * of functional interfaces (interfaces with a single abstract method) in a more
 * concise way. They provide a clear and expressive way to represent behavior as
 * data.
 *
 * Lambda expressions can have its own local variables, but they cannot modify
 * the local variables of the enclosing scope unless those variables are
 * effectively final. In the provided code, the lambda expression inside the
 * `method1` method of the `Demo` class can access the instance variable `d`,
 * but it cannot modify any local variables from the enclosing method.But it can
 * access the instance variable `d` of the `Demo` class. This is because
 * instance variables are part of the object's state and can be accessed by any
 * method or inner class (including lambda expressions) within that object.
 *
 * Lambda expressions can also be used as an object of a functional interface,
 * allowing you to pass behavior as parameters to methods or store them in
 * variables. This makes it easier to work with collections, streams, and other
 * APIs that rely on functional programming concepts.
 *
 *
 */
