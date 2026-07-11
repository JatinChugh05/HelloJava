import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class STREAM_API_3 {

    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();

        list.add(55);
        list.add(12);
        list.add(80);
        list.add(72);
        list.add(44);

        /// We can also do this using Method Chaining because every intermediate
        /// method returns a Stream interface reference. Internally, the returned
        /// object may be of different implementation classes (such as
        /// ReferencePipeline), but due to polymorphism they are returned as
        /// Stream references. Therefore, we can immediately call the next
        /// Stream method on the returned object.

        /// "The actual returned objects may be different implementation objects,
        ///  but their reference type is Stream, so method chaining is possible."

        list.stream().sorted().map(n->n*2).forEach(n->System.out.println(n));

        /// Now take one another Example

        List<String> list1 = new ArrayList<>();

        list1.add("Alien");
        list1.add("Java");
        list1.add("Telusko");

        System.out.println(list1);

        /// now suppose if we want to convert List to Set then without affecting the original list we can  use the Stream

        Set<String> set = list1.stream().collect(Collectors.toSet());
        System.out.println(set);

    }

}

/// //  Method Chaining -:
///
/// /// # Method Chaining in Java (Related to Stream API)
/// /// ## What is Method Chaining?
/// /// Method Chaining is a technique in which multiple methods are called one after another on the object returned by the previous method.
/// ///
/// /// Example:
/// ///
/// /// ```java
/// /// obj.method1()
/// ///    .method2()
/// ///    .method3();
/// /// ```
/// ///
/// /// The chain continues only if each method returns an object.
/// ///
/// /// If any method returns `void`, the chain stops because there is no object available to call the next method.
/// ///
/// /// ---
/// ///
/// /// ## Example without Streams
/// ///
/// /// ```java
/// /// class Student {
/// ///
/// ///     Student study() {
/// ///         System.out.println("Studying...");
/// ///         return this;
/// ///     }
/// ///
/// ///     Student eat() {
/// ///         System.out.println("Eating...");
/// ///         return this;
/// ///     }
/// ///
/// ///     void sleep() {
/// ///         System.out.println("Sleeping...");
/// ///     }
/// /// }
/// /// ```
/// ///
/// /// Usage:
/// ///
/// /// ```java
/// /// Student s = new Student();
/// ///
/// /// s.study()
/// ///  .eat()
/// ///  .sleep();
/// /// ```
/// ///
/// /// Flow:
/// ///
/// /// ```
/// /// Student Object
/// ///       │
/// /// study()
/// ///       │
/// /// returns Student
/// ///       │
/// /// eat()
/// ///       │
/// /// returns Student
/// ///       │
/// /// sleep()
/// ///       │
/// /// returns void
/// /// ```
/// ///
/// /// Notice that `study()` and `eat()` return the same object (`this`), so the chain continues.
/// ///
/// /// `sleep()` returns `void`, therefore the chain ends.
/// ///
/// /// ---
/// ///
/// /// # Method Chaining in Stream API
/// ///
/// /// Example:
/// ///
/// /// ```java
/// /// list.stream()
/// ///     .filter(...)
/// ///     .map(...)
/// ///     .sorted()
/// ///     .forEach(...);
/// /// ```
/// ///
/// /// ### Step 1
/// ///
/// /// ```java
/// /// list.stream();
/// /// ```
/// ///
/// /// Returns a `Stream`.
/// ///
/// /// Now Java has a Stream object.
/// ///
/// /// ---
/// ///
/// /// ### Step 2
/// ///
/// /// ```java
/// /// .filter(...)
/// /// ```
/// ///
/// /// Returns another `Stream`.
/// ///
/// /// Therefore Java can call the next method.
/// ///
/// /// ---
/// ///
/// /// ### Step 3
/// ///
/// /// ```java
/// /// .map(...)
/// /// ```
/// ///
/// /// Returns another `Stream`.
/// ///
/// /// Therefore the chain continues.
/// ///
/// /// ---
/// ///
/// /// ### Step 4
/// ///
/// /// ```java
/// /// .sorted()
/// /// ```
/// ///
/// /// Returns another `Stream`.
/// ///
/// /// Therefore Java can call another method.
/// ///
/// /// ---
/// ///
/// /// ### Step 5
/// ///
/// /// ```java
/// /// .forEach(...)
/// /// ```
/// ///
/// /// Returns `void`.
/// ///
/// /// Now Java has no object.
/// ///
/// /// Therefore the chain ends.
/// ///
/// /// ---
/// ///
/// /// ## Flow Diagram
/// ///
/// /// ```
/// /// list
/// ///
/// ///  │
/// ///  ▼
/// ///
/// /// stream()
/// ///
/// ///  │
/// ///  ▼
/// ///
/// /// Stream
/// ///
/// ///  │
/// ///
/// /// filter()
/// ///
/// ///  │
/// ///  ▼
/// ///
/// /// Stream
/// ///
/// ///  │
/// ///
/// /// map()
/// ///
/// ///  │
/// ///  ▼
/// ///
/// /// Stream
/// ///
/// ///  │
/// ///
/// /// sorted()
/// ///
/// ///  │
/// ///  ▼
/// ///
/// /// Stream
/// ///  │
/// ///
/// /// forEach()
/// ///
/// ///  │
/// ///  ▼
/// ///
/// /// void
/// ///
/// /// Chain Ends
/// /// ```
/// ///
/// /// ---
/// ///
/// /// ## Relation with Stream Implementation
/// ///
/// /// Conceptually, imagine:
/// ///
/// /// ```java
/// /// class ReferencePipeline<T> implements Stream<T>
/// /// {
/// ///     Stream<T> filter(...)
/// ///     {
/// ///         return new ReferencePipeline<>();
/// ///     }
/// ///
/// ///     Stream<T> map(...)
/// ///     {
/// ///         return new ReferencePipeline<>();
/// ///     }
/// ///
/// ///     Stream<T> sorted()
/// ///     {
/// ///         return new ReferencePipeline<>();
/// ///     }
/// ///
/// ///     void forEach(...)
/// ///     {
/// ///     }
/// /// }
/// /// ```
/// ///
/// /// Each intermediate operation returns another object implementing the `Stream` interface, allowing the next method to be called.
/// ///
/// /// The terminal operation returns `void` (or another non-Stream type), so the chain stops.
/// ///
/// /// ---
/// ///
/// /// # Important Points
/// ///
/// /// * Method Chaining works because each intermediate method returns an object.
/// /// * In Stream API, every intermediate operation returns another `Stream`.
/// /// * The terminal operation (`forEach()`, `collect()`, `count()`, etc.) does **not** return a `Stream`, so no further Stream methods can be chained.
/// /// * Method chaining makes the code more readable and avoids creating multiple temporary variables.
/// ///
/// /// ---
/// ///
/// /// # One-Line Definition
/// ///
/// /// **Method Chaining is a programming technique in which each method returns an object, allowing the next method to be called immediately. In the Stream API, intermediate operations return a ****`Stream`****, enabling chaining, while terminal operations end the chain because they do not return a ****`Stream`****.****.filter(...)**
/// ///
/// /// **    .map(...)**
/// ///
/// /// **    .sorted()**
/// ///
/// /// **    .forEach(...);**