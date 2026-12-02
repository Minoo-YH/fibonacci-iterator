// Defines the package of this class
package iterator.fibonacci;

// Imports Java's built-in Iterator interface
import java.util.Iterator;

// Client class that demonstrates the Fibonacci sequence
public class Main {

    // Entry point of the program
    public static void main(String[] args) {

        // Creates a FibonacciSequence object
        Sequence sequence = new FibonacciSequence();

        // Gets a new iterator from the sequence
        Iterator<Integer> iterator = sequence.iterator();

        // Counts how many numbers have been printed
        int counter = 0;

        // Continues while the iterator has a next element
        while (iterator.hasNext()) {

            // Gets and prints the current Fibonacci number
            System.out.println(iterator.next());

            // Increases the counter by one
            counter++;

            // Stops the iteration after printing 10 numbers
            if (counter == 10) {
                break;
            }
        }

        // End of the program
    }
}