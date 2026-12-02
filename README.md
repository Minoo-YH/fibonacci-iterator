# Fibonacci Iterator

This is a Java assignment about the Iterator design pattern.

The program generates Fibonacci numbers without storing them in a list.

## Classes

- Sequence: Defines the iterator method.
- FibonacciSequence: Calculates Fibonacci numbers.
- FibonacciIterator: Manages the state and iteration.
- Main: Prints the first 10 numbers.

## Design decision

I decided to keep the state inside FibonacciIterator so each iterator can work independently.

## Result

1, 1, 2, 3, 5, 8, 13, 21, 34, 55

![Fibonacci example](1.png)

## How to run

Open the project in IntelliJ IDEA and run Main.java.

## Reference

[Teacher's Ring example](https://github.com/vesavvo/design_patterns/tree/master/src/main/java/iterator/ring)
