import java.util.*;
import java.util.function.*;

class Pair<T, U> {
    private T first;
    private U second;

    public Pair(T first, U second) {
        this.first = first;
        this.second = second;
    }

    public T getFirst() {
        return first;
    }

    public U getSecond() {
        return second;
    }

    public void setFirst(T first) {
        this.first = first;
    }

    public void setSecond(U second) {
        this.second = second;
    }

    @Override
    public String toString() {
        return "(" + first + ", " + second + ")";
    }
}

class BoundedStack<T> {
    private final int capacity;
    private final Stack<T> stack;

    public BoundedStack(int capacity) {
        this.capacity = capacity;
        this.stack = new Stack<>();
    }

    public void push(T item) throws Exception {
        if (stack.size() >= capacity)
            throw new Exception("Stack overflow! Max size = " + capacity);
        stack.push(item);
    }

    public T pop() {
        if (stack.isEmpty()) {
            return null;
        }
        return stack.pop();
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }

    public int size() {
        return stack.size();
    }

    @Override
    public String toString() {
        return stack.toString();
    }
}

class TypedRepository<T> {
    private List<T> items = new ArrayList<>();

    public void add(T item) {
        items.add(item);
    }

    public List<T> getAll() {
        return items;
    }

    public List<T> filter(Predicate<T> condition) {
        List<T> result = new ArrayList<>();
        for (T item : items) {
            if (condition.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    public List<T> sort(Comparator<T> comparator) {
        List<T> sorted = new ArrayList<>(items);
        sorted.sort(comparator);
        return sorted;
    }
}

class Student {
    String name;
    int marks;

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + " (" + marks + ")";
    }
}

class Book {
    String title;
    double price;

    public Book(String title, double price) {
        this.title = title;
        this.price = price;
    }

    @Override
    public String toString() {
        return title + " - $" + price;
    }
}

public class Main {
    public static void main(String[] args) {
        try {
            Pair<String, Integer> studentAge = new Pair<>("Brijraj", 16);
            System.out.println("Pair Example: " + studentAge);

            BoundedStack<String> messages = new BoundedStack<>(2);
            messages.push("I am");
            messages.push("Black Sabbath");
            System.out.println("Stack: " + messages);
            System.out.println("Pop: " + messages.pop());

            TypedRepository<Student> studentRepo = new TypedRepository<>();
            studentRepo.add(new Student("Brijraj Singh Bhati", 100));
            studentRepo.add(new Student("Mariam Bhati", 99));
            studentRepo.add(new Student("Aaryan Pol", 78));

            System.out.println("\n High Scorers (marks>80): " + studentRepo.filter(s -> s.marks > 80));

            System.out.println(
                    "Students Sorted by their marks: " + studentRepo.sort(Comparator.comparingInt(s -> s.marks)));

            TypedRepository<Book> bookRepo = new TypedRepository<>();
            bookRepo.add(new Book("Steal Like an Artist", 12));
            bookRepo.add(new Book("Think Like an Artist", 36));
            bookRepo.add(new Book("Be an Artist", 12));

            System.out.println("\n Affordable Books (Price<15): " + bookRepo.filter(b -> b.price < 15));
            System.out.println("Books Sorted by price: " + bookRepo.sort(Comparator.comparingDouble(b -> b.price)));

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}