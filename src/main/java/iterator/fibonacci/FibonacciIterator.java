// Defines the package of this class
package iterator.fibonacci;

// Imports Java's built-in Iterator interface
import java.util.Iterator;

// Implements the Iterator interface for integer values
public class FibonacciIterator implements Iterator<Integer> {

    // Reference to the sequence used to calculate numbers
    private FibonacciSequence sequence;

    // Initial values of the Fibonacci sequence
    // State is stored here so each iterator works independently
    private int first = 1;
    private int second = 1;

    // Constructor receives the FibonacciSequence object
    public FibonacciIterator(FibonacciSequence sequence) {
        this.sequence = sequence;
    }

    // The Fibonacci sequence has no mathematical end
    // The client is responsible for stopping the iteration
    @Override
    public boolean hasNext() {
        return true;
    }

    // Returns the current number and prepares the next one
    @Override
    public Integer next() {

        // Saves the current number before updating the state
        int current = first;

        // Calculates the next Fibonacci number
        int next = sequence.generateNext(first, second);

        // Moves the second number into the first position
        first = second;

        // Updates the second number with the calculated value
        second = next;

        // Returns the saved number to the client
        return current;
    }
}