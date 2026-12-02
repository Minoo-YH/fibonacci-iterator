// Defines the package of this class
package iterator.fibonacci;

// Imports Java's built-in Iterator interface
import java.util.Iterator;

// Implements the contract defined in the Sequence interface
public class FibonacciSequence implements Sequence {

    // Calculates the next Fibonacci number
    // by adding the two previous numbers
    public int generateNext(int first, int second) {

        // Returns the sum of the two numbers
        return first + second;
    }

    // Implements the iterator method from the Sequence interface
    @Override
    public Iterator<Integer> iterator() {

        // Creates a new independent FibonacciIterator
        // "this" passes the current FibonacciSequence object
        // to the iterator
        return new FibonacciIterator(this);
    }
}