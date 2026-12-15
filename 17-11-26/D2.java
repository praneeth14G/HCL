import java.util.*;
import java.util.function.*;

interface MyInterface {
    void display();
}

interface Add {
    int sum(int a, int b);
}

interface Check {
    boolean isEven(int n);
}

public class D2 {
    public static void main(String[] args) {

        
        MyInterface obj1 = () -> System.out.println("Hello Java");
        obj1.display();

        
        Consumer<String> obj2 = name -> System.out.println("Hello " + name);
        obj2.accept("Sai");

        
        Add obj3 = (a, b) -> a + b;
        System.out.println("Sum: " + obj3.sum(10, 20));

        
        BiFunction<Integer, Integer, Integer> obj4 = (a, b) -> a * b;
        System.out.println("Multiplication: " + obj4.apply(5, 4));

        
        Check obj5 = n -> n % 2 == 0;
        System.out.println("Is Even: " + obj5.isEven(10));

        
        Function<Integer, Integer> obj6 = n -> n * n;
        System.out.println("Square: " + obj6.apply(5));

        
        BiFunction<Integer, Integer, Integer> obj7 = (a, b) -> {
            int sum = a + b;
            int product = a * b;
            System.out.println("Sum: " + sum);
            return product;
        };
        System.out.println("Product: " + obj7.apply(10, 5));

        
        ArrayList<Integer> list = new ArrayList<>(
            Arrays.asList(10, 20, 30, 40)
        );

        System.out.println("ArrayList elements:");
        list.forEach(n -> System.out.println(n));

        
        ArrayList<Integer> numbers = new ArrayList<>(
            Arrays.asList(50, 10, 40, 20, 30)
        );

        numbers.sort((a, b) -> a - b);
        System.out.println("Sorted List: " + numbers);

        
        Runnable r = () -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Thread: " + i);
            }
        };

        Thread t = new Thread(r);
        t.start();

        
        Predicate<Integer> p = n -> n % 2 == 0;
        System.out.println("Predicate: " + p.test(10));

        
        Function<Integer, Integer> f = n -> n * n;
        System.out.println("Function: " + f.apply(6));

       
        Consumer<String> c = name ->
            System.out.println("Welcome " + name);
        c.accept("Sai");

        
        Supplier<Integer> s = () -> 100;
        System.out.println("Supplier: " + s.get());
    }
}